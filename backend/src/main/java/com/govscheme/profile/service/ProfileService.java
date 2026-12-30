package com.govscheme.profile.service;

import com.govscheme.profile.dto.ProfileRequest;
import com.govscheme.profile.dto.ProfileResponse;
import com.govscheme.profile.entity.EducationDetails;
import com.govscheme.profile.entity.FamilyDetails;
import com.govscheme.profile.entity.IncomeDetails;
import com.govscheme.profile.entity.OccupationDetails;
import com.govscheme.profile.entity.Profile;
import com.govscheme.profile.repository.EducationDetailsRepository;
import com.govscheme.profile.repository.FamilyDetailsRepository;
import com.govscheme.profile.repository.IncomeDetailsRepository;
import com.govscheme.profile.repository.OccupationDetailsRepository;
import com.govscheme.profile.repository.ProfileRepository;
import com.govscheme.user.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ProfileService {

    private final ProfileRepository profiles;
    private final EducationDetailsRepository educations;
    private final OccupationDetailsRepository occupations;
    private final IncomeDetailsRepository incomes;
    private final FamilyDetailsRepository families;
    private final UserRepository users;

    public ProfileService(ProfileRepository profiles,
                          EducationDetailsRepository educations,
                          OccupationDetailsRepository occupations,
                          IncomeDetailsRepository incomes,
                          FamilyDetailsRepository families,
                          UserRepository users) {
        this.profiles = profiles;
        this.educations = educations;
        this.occupations = occupations;
        this.incomes = incomes;
        this.families = families;
        this.users = users;
    }

    @Transactional
    public ProfileResponse save(Long userId, ProfileRequest request) {
        Profile profile = profiles.findByUserId(userId).orElseGet(() -> {
            Profile created = new Profile();
            created.setUser(users.getReferenceById(userId));
            return created;
        });

        profile.setUserType(request.userType());
        profile.setDateOfBirth(request.dateOfBirth());
        profile.setGender(request.gender());
        profile.setCategory(request.category());
        profile.setMaritalStatus(request.maritalStatus());
        profile.setResidenceArea(request.residenceArea());
        profile.setRationCardType(request.rationCardType());
        profile.setDisabilityPercentage(request.disabilityPercentage());
        profile.setBelongsToMinority(request.belongsToMinority());
        profile.setStateId(request.stateId());
        profile.setDistrictId(request.districtId());
        profile.setTalukaId(request.talukaId());
        profile.setLocalityId(request.localityId());
        profile = profiles.save(profile);

        saveEducation(profile, request.education());
        saveOccupation(profile, request.occupation());
        saveIncome(profile, request.income());
        saveFamily(profile, request.family());

        return toResponse(profile);
    }

    @Transactional(readOnly = true)
    public ProfileResponse get(Long userId) {
        Profile profile = profiles.findByUserId(userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Profile not found"));
        return toResponse(profile);
    }

    private void saveEducation(Profile profile, ProfileRequest.Education data) {
        var existing = educations.findByProfileId(profile.getId());
        if (data == null) {
            existing.ifPresent(educations::delete);
            return;
        }
        EducationDetails details = existing.orElseGet(EducationDetails::new);
        details.setProfile(profile);
        details.setEducationLevel(data.educationLevel());
        details.setCourse(data.course());
        educations.save(details);
    }

    private void saveOccupation(Profile profile, ProfileRequest.Occupation data) {
        var existing = occupations.findByProfileId(profile.getId());
        if (data == null) {
            existing.ifPresent(occupations::delete);
            return;
        }
        OccupationDetails details = existing.orElseGet(OccupationDetails::new);
        details.setProfile(profile);
        details.setOccupation(data.occupation());
        details.setLandHoldingAcres(data.landHoldingAcres());
        occupations.save(details);
    }

    private void saveIncome(Profile profile, ProfileRequest.Income data) {
        var existing = incomes.findByProfileId(profile.getId());
        if (data == null) {
            existing.ifPresent(incomes::delete);
            return;
        }
        IncomeDetails details = existing.orElseGet(IncomeDetails::new);
        details.setProfile(profile);
        details.setAnnualIncome(data.annualIncome());
        incomes.save(details);
    }

    private void saveFamily(Profile profile, ProfileRequest.Family data) {
        var existing = families.findByProfileId(profile.getId());
        if (data == null) {
            existing.ifPresent(families::delete);
            return;
        }
        FamilyDetails details = existing.orElseGet(FamilyDetails::new);
        details.setProfile(profile);
        details.setFamilySize(data.familySize());
        families.save(details);
    }

    private ProfileResponse toResponse(Profile profile) {
        Long id = profile.getId();
        return new ProfileResponse(
                profile.getUserType(),
                AgeCalculator.currentAge(profile.getDateOfBirth()),
                profile.getDateOfBirth(),
                profile.getGender(),
                profile.getCategory(),
                profile.getMaritalStatus(),
                profile.getResidenceArea(),
                profile.getRationCardType(),
                profile.getDisabilityPercentage(),
                profile.getBelongsToMinority(),
                profile.getStateId(),
                profile.getDistrictId(),
                profile.getTalukaId(),
                profile.getLocalityId(),
                educations.findByProfileId(id)
                        .map(e -> new ProfileRequest.Education(e.getEducationLevel(), e.getCourse()))
                        .orElse(null),
                occupations.findByProfileId(id)
                        .map(o -> new ProfileRequest.Occupation(o.getOccupation(), o.getLandHoldingAcres()))
                        .orElse(null),
                incomes.findByProfileId(id)
                        .map(i -> new ProfileRequest.Income(i.getAnnualIncome()))
                        .orElse(null),
                families.findByProfileId(id)
                        .map(f -> new ProfileRequest.Family(f.getFamilySize()))
                        .orElse(null));
    }
}