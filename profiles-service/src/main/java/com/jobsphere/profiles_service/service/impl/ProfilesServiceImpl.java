package com.jobsphere.profiles_service.service.impl;

import com.jobsphere.profiles_service.context.UserContextHolder;
import com.jobsphere.profiles_service.dto.request.*;
import com.jobsphere.profiles_service.dto.response.ProfileResponse;
import com.jobsphere.profiles_service.entity.*;
import com.jobsphere.profiles_service.enums.IdPrefix;
import com.jobsphere.profiles_service.enums.ProfileStatus;
import com.jobsphere.profiles_service.enums.Role;
import com.jobsphere.profiles_service.exception.DuplicateUserIdException;
import com.jobsphere.profiles_service.exception.ResourceNotFoundException;
import com.jobsphere.profiles_service.repository.*;
import com.jobsphere.profiles_service.service.ProfilesService;
import com.jobsphere.profiles_service.utils.IdGenerator;
import com.jobsphere.profiles_service.utils.mapper.*;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
@Transactional
public class ProfilesServiceImpl implements ProfilesService {

    private final ProfileRepository profileRepository;
    private final JobSeekerRepository jobSeekerRepository;
    private final RecruiterRepository recruiterRepository;

    private final EducationRepository educationRepository;
    private final EmploymentRepository employmentRepository;
    private final PreferenceRepository preferenceRepository;
    private final SkillRepository skillRepository;

    private final ProfileMapper profileMapper;
    private final JobSeekerMapper jobSeekerMapper;
    private final RecruiterMapper recruiterMapper;
    private final EducationMapper educationMapper;
    private final EmploymentMapper employmentMapper;
    private final PreferenceMapper preferenceMapper;



    @Override
    public ProfileResponse createProfile(CreateProfileRequest request) {

        String userId = UserContextHolder.getUserContext().getUserId();
        Role role = UserContextHolder.getUserContext().getRole();

        profileRepository.findByUserId(userId).ifPresent(profile -> {
            throw new DuplicateUserIdException("UserId already exists.");
        });

        Profile profile = profileMapper.toEntity(request);

        Profile.builder()
                .id(IdGenerator.generateId())
                .userId(userId)
                .role(role)
                .status(ProfileStatus.ACTIVE)
                .build();

        profileRepository.save(profile);

        if(role == Role.JOB_SEEKER){
            createJobSeekerProfile(profile.getId(), request);
        }else if(role == Role.RECRUITER){
            createRecruiterProfile(profile.getId(), request);
        }

        return getProfile();
    }

    @Override
    public ProfileResponse getProfile() {

        String userId = UserContextHolder.getUserContext().getUserId();

        Profile profile = profileRepository.findByUserId(userId).orElseThrow(
                () -> new ResourceNotFoundException("Profile Doesn't Exists")
        );

        ProfileResponse response = profileMapper.toResponse(profile);

        if(profile.getRole() == Role.JOB_SEEKER){
            jobSeekerMapper.updateJobSeekerProfile(
                    (JobSeekerProfile) jobSeekerRepository.findByProfileId(profile.getId()).orElse(null),
                    response
            );

            response.setSkills(skillRepository.findByProfileId(profile.getId()).getSkills());

            educationMapper.updateEducation(
                    educationRepository.findByProfileId(profile.getId()),
                    response
            );

            employmentMapper.updateEmployment(
                    employmentRepository.findByProfileId(profile.getId()),
                    response
            );

            preferenceMapper.updatePreferences(
                    (Preference) preferenceRepository.findByProfileId(profile.getId()),
                    response
            );

        }else if(profile.getRole() == Role.RECRUITER){
            recruiterMapper.updateRecruiterProfile(
                    (RecruiterProfile) recruiterRepository.findByProfileId(profile.getId()).orElse(null),
                    response
            );
        }

        return response;
    }

    @Override
    public ProfileResponse updateProfile(UpdateProfileRequest request) {

        String userId = UserContextHolder.getUserContext().getUserId();
        Role role = UserContextHolder.getUserContext().getRole();

        Profile profile = profileRepository.findByUserId(userId).orElseThrow(
                () -> new ResourceNotFoundException("Profile Doesn't Exists")
        );

        profile.setFullName(request.getFullName());
        profile.setHeadline(request.getHeadline());
        profile.setSummary(request.getSummary());
        profile.setEmail(request.getEmail());
        profile.setPhone(request.getPhone());

        profileRepository.save(profile);

        if(role == Role.JOB_SEEKER){
            updateJobSeekerProfile(profile.getId(), request);
        }else if(role == Role.RECRUITER){
            updateRecruiterProfile(profile.getId(), request);
        }

        return getProfile();
    }

    @Override
    public void deleteProfile() {
        String userId = UserContextHolder.getUserContext().getUserId();

        Profile profile = profileRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Profile not found"));

        if (ProfileStatus.DELETED.equals(profile.getStatus())) {
            return;
        }

        profile.setStatus(ProfileStatus.DELETED);
        profileRepository.save(profile);
    }

    private void createRecruiterProfile(String profileId, CreateProfileRequest request) {

        RecruiterProfile recruiterProfile = recruiterMapper.toEntity(request);

        RecruiterProfile.builder()
                .id(IdGenerator.generateIdWithPrefix(IdPrefix.RECRUITER))
                .profileId(profileId)
                .companyName(request.getCompanyName())
                .designation(request.getDesignation())
                .companyDescription(request.getCompanyDescription())
                .companyWebsite(request.getCompanyWebsite())
                .build();

        recruiterRepository.save(recruiterProfile);
    }

    private void createJobSeekerProfile(String profileId, CreateProfileRequest request) {

        JobSeekerProfile jobSeekerProfile = jobSeekerMapper.toEntity(request);

        JobSeekerProfile.builder()
                .id(IdGenerator.generateIdWithPrefix(IdPrefix.JOB_SEEKER))
                .profileId(profileId)
                .build();

        jobSeekerRepository.save(jobSeekerProfile);

        if(request.getEducation() != null && !request.getEducation().isEmpty())
            createOrUpdateEducation(profileId, request.getEducation());

        if(request.getEmployment() != null && !request.getEmployment().isEmpty())
            createOrUpdateEmployment(profileId, request.getEmployment());

        if(request.getSkills() != null && !request.getSkills().isEmpty())
            createOrUpdateSkills(profileId, request.getSkills());

        if(request.getPreference() != null)
            createOrUpdatePreferences(profileId, request.getPreference());
    }

    private void updateRecruiterProfile(String profileId, UpdateProfileRequest request) {

        RecruiterProfile recruiterProfile = (RecruiterProfile) recruiterRepository.findByProfileId(profileId)
                .orElseThrow(() -> new ResourceNotFoundException("Recruiter record doesn't exists.")
                );

        recruiterProfile.setDesignation(request.getDesignation());
        recruiterProfile.setCompanyDescription(request.getCompanyDescription());
        recruiterProfile.setCompanyWebsite(request.getCompanyWebsite());
        recruiterProfile.setCompanyName(request.getCompanyName());

        recruiterRepository.save(recruiterProfile);

    }

    private void updateJobSeekerProfile(String profileId, UpdateProfileRequest request) {

        JobSeekerProfile jobSeekerProfile = (JobSeekerProfile) jobSeekerRepository.findByProfileId(profileId)
                .orElseThrow(() -> new ResourceNotFoundException("Job Seeker record doesn't exists.")
                );

        jobSeekerProfile.setTotalExperienceYears(request.getTotalExperienceYears());
        jobSeekerProfile.setCurrentCtc(request.getCurrentCtc());
        jobSeekerProfile.setNoticePeriodDays(request.getNoticePeriodDays());

        jobSeekerRepository.save(jobSeekerProfile);

        if(request.getEducation() != null && !request.getEducation().isEmpty())
            createOrUpdateEducation(profileId, request.getEducation());

        if(request.getEmployment() != null && !request.getEmployment().isEmpty())
            createOrUpdateEmployment(profileId, request.getEmployment());

        if(request.getSkills() != null && !request.getSkills().isEmpty())
            createOrUpdateSkills(profileId, request.getSkills());

        if(request.getPreference() != null)
            createOrUpdatePreferences(profileId, request.getPreference());

    }

    private void createOrUpdateSkills(String profileId, List<String> skills) {

        Skill existingSkills = skillRepository.findByProfileId(profileId);

        if(existingSkills != null) {

            existingSkills.setSkills(skills);
            skillRepository.save(existingSkills);

        }else{

            Skill skill1 = Skill.builder()
                    .id(IdGenerator.generateIdWithPrefix(IdPrefix.SKILLS))
                    .skills(skills)
                    .build();

            skillRepository.save(skill1);
        }

    }

    private void createOrUpdatePreferences(String profileId, PreferenceDto preference) {

        Preference existingPreference = (Preference) preferenceRepository.findByProfileId(profileId);

        if(existingPreference != null){

            existingPreference.setPreferredLocations(preference.getPreferredLocations());
            existingPreference.setPreferredJobType(preference.getPreferredJobType());
            existingPreference.setExpectedSalaryMin(preference.getExpectedSalaryMin());
            existingPreference.setExpectedSalaryMax(preference.getExpectedSalaryMax());
            existingPreference.setCurrency(preference.getCurrency());
            existingPreference.setNoticePeriodDays(preference.getNoticePeriodDays());
            existingPreference.setWillingToRelocate(preference.getWillingToRelocate());

            preferenceRepository.save(existingPreference);

        }else{

            Preference preference1 = Preference.builder()
                    .id(IdGenerator.generateIdWithPrefix(IdPrefix.PREFERENCE))
                    .preferredLocations(preference.getPreferredLocations())
                    .expectedSalaryMax(preference.getExpectedSalaryMax())
                    .expectedSalaryMin(preference.getExpectedSalaryMin())
                    .currency(preference.getCurrency())
                    .noticePeriodDays(preference.getNoticePeriodDays())
                    .preferredJobType(preference.getPreferredJobType())
                    .willingToRelocate(preference.getWillingToRelocate())
                    .build();

            preferenceRepository.save(preference1);
        }

    }

    private void createOrUpdateEmployment(String profileId, List<EmploymentDto> employment) {

        List<Employment> existingEmployments = employmentRepository.findByProfileId(profileId);

        Map<String, Employment> existingEmploymentMap = existingEmployments.stream()
                .collect(Collectors.toMap(Employment::getId, e->e));

        List<Employment> employmentsToSave = new ArrayList<>();

        for(EmploymentDto emp : employment){

            if(emp.getId() != null && existingEmploymentMap.containsKey(emp.getId())){

                Employment employment1 =  existingEmploymentMap.get(emp.getId());

                employment1.setCompanyName(emp.getCompanyName());
                employment1.setDesignation(emp.getDesignation());
                employment1.setDescription(emp.getDescription());
                employment1.setStartDate(emp.getStartDate());
                employment1.setEndDate(emp.getEndDate());
                employment1.setLocation(emp.getLocation());
                employment1.setCurrentlyWorking(emp.getCurrentlyWorking());

                employmentsToSave.add(employment1);


            }else{

                Employment employment1 =  Employment.builder()
                        .id(IdGenerator.generateIdWithPrefix(IdPrefix.EMPLOYMENT))
                        .profileId(profileId)
                        .companyName(emp.getCompanyName())
                        .description(emp.getDescription())
                        .designation(emp.getDesignation())
                        .location(emp.getLocation())
                        .startDate(emp.getStartDate())
                        .endDate(emp.getEndDate())
                        .currentlyWorking(emp.getCurrentlyWorking())
                        .build();

                employmentRepository.save(employment1);
            }
        }

        if(!existingEmploymentMap.isEmpty()){
            employmentRepository.deleteAll(existingEmploymentMap.values());
        }

        employmentRepository.saveAll(employmentsToSave);
    }

    private void createOrUpdateEducation(String profileId, List<EducationDto> education) {

        List<Education> existingEducation = educationRepository.findByProfileId(profileId);

        Map<String, Education> existingEducationMap = existingEducation.stream()
                .collect(Collectors.toMap(Education::getId, e -> e));

        List<Education> educationToSave =  new ArrayList<>();

        for(EducationDto edu : education){

//            Update existing education records
            if(edu.getId() != null && existingEducationMap.containsKey(edu.getId())){

                Education education1 =  existingEducationMap.get(edu.getId());

                education1.setDegree(edu.getDegree());
                education1.setInstitution(edu.getInstitution());
                education1.setStartYear(edu.getStartYear());
                education1.setEndYear(edu.getEndYear());
                education1.setGrade(edu.getGrade());

                educationToSave.add(education1);

            }else{

//                Create new education records
                Education education1 = Education.builder()
                        .id(IdGenerator.generateIdWithPrefix(IdPrefix.EDUCATION))
                        .profileId(profileId)
                        .degree(edu.getDegree())
                        .institution(edu.getInstitution())
                        .startYear(edu.getStartYear())
                        .endYear(edu.getEndYear())
                        .grade(edu.getGrade())
                        .build();

                educationToSave.add(education1);
            }
        }

        if(!existingEducationMap.isEmpty()){
            educationRepository.deleteAll(existingEducationMap.values());
        }

        educationRepository.saveAll(educationToSave);
    }
    

}
