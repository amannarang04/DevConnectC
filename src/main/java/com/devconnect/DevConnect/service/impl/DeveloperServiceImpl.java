package com.devconnect.DevConnect.service.impl;

import com.devconnect.DevConnect.dto.developer.*;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Skill;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.SkillRepository;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class DeveloperServiceImpl implements DeveloperService {
    private final DeveloperRepository repository;
    private final SkillRepository skillRepository;
    public DeveloperServiceImpl(DeveloperRepository repository, SkillRepository skillRepository) { this.repository = repository; this.skillRepository = skillRepository; }
    @Override @Transactional(readOnly = true)
    public List<DeveloperResponse> getAllDevelopers() { return repository.findAll().stream().map(this::toResponse).toList(); }
    @Override @Transactional(readOnly = true)
    public Optional<DeveloperResponse> getDeveloperById(Long id) { return repository.findById(id).map(this::toResponse); }
    @Override @Transactional(readOnly = true)
    public List<DeveloperResponse> getDeveloperBySkill(String skill) { return repository.getDeveloperBySkill(skill).stream().map(this::toResponse).toList(); }
    @Override
    public DeveloperResponse createDeveloper(CreateDeveloperRequest request) {
        if (repository.findByEmail(request.getEmail()).isPresent() || repository.findByPhoneNumber(request.getPhoneNumber()).isPresent()) throw new IllegalArgumentException("A developer with this email or phone number already exists");
        Developer d = new Developer();
        d.setName(request.getName()); d.setEmail(request.getEmail()); d.setPhoneNumber(request.getPhoneNumber()); d.setBio(request.getBio()); d.setCity(request.getCity());
        d.setYearsOfExperience(request.getYearsOfExperience() == null ? null : request.getYearsOfExperience().doubleValue()); d.setGithubInURL(request.getGithubUrl()); d.setLinkedInURL(request.getLinkedInUrl()); d.setSkills(toSkills(request.getSkills()));
        return toResponse(repository.save(d));
    }
    @Override
    public Optional<DeveloperResponse> replaceDeveloper(Long id, UpdateDeveloperRequest r) { return repository.findById(id).map(d -> { d.setName(r.getName()); d.setEmail(r.getEmail()); d.setPhoneNumber(r.getPhoneNumber()); d.setBio(r.getBio()); d.setCity(r.getCity()); d.setYearsOfExperience(r.getYearsOfExperience()); d.setGithubInURL(r.getGithubUrl()); d.setLinkedInURL(r.getLinkedInUrl()); d.setSkills(toSkills(r.getSkills())); return toResponse(repository.save(d)); }); }
    @Override
    public Optional<DeveloperResponse> updateDeveloper(Long id, UpdateDeveloperRequest r) { return repository.findById(id).map(d -> { if (r.getName()!=null) d.setName(r.getName()); if (r.getEmail()!=null) d.setEmail(r.getEmail()); if (r.getPhoneNumber()!=null) d.setPhoneNumber(r.getPhoneNumber()); if (r.getBio()!=null) d.setBio(r.getBio()); if (r.getCity()!=null) d.setCity(r.getCity()); if (r.getYearsOfExperience()!=null) d.setYearsOfExperience(r.getYearsOfExperience()); if (r.getGithubUrl()!=null) d.setGithubInURL(r.getGithubUrl()); if (r.getLinkedInUrl()!=null) d.setLinkedInURL(r.getLinkedInUrl()); if (r.getSkills()!=null) d.setSkills(toSkills(r.getSkills())); return toResponse(repository.save(d)); }); }
    private List<Skill> toSkills(List<String> names) { return names == null ? List.of() : names.stream().filter(n -> n != null && !n.isBlank()).map(String::trim).distinct().map(n -> skillRepository.findByNameIgnoreCase(n).orElseGet(() -> skillRepository.save(new Skill(n)))).toList(); }
    private DeveloperResponse toResponse(Developer d) { return new DeveloperResponse(d.getId(), d.getName(), d.getEmail(), d.getPhoneNumber(), d.getBio(), d.getCity(), d.getSkills().stream().map(Skill::getName).toList(), d.getGithubInURL(), d.getLinkedInURL(), d.getYearsOfExperience(), d.getCreatedAt(), d.getUpdatedAt()); }
}
