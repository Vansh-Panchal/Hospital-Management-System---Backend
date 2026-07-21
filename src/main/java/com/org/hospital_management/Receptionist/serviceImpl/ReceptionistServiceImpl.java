package com.org.hospital_management.Receptionist.serviceImpl;

import com.org.hospital_management.Receptionist.Mapper.ReceptionistMapper;
import com.org.hospital_management.Receptionist.dto.ReceptionistRequest;
import com.org.hospital_management.Receptionist.dto.ReceptionistResponse;
import com.org.hospital_management.Receptionist.entity.Receptionist;
import com.org.hospital_management.Receptionist.repository.ReceptionistRepository;
import com.org.hospital_management.Receptionist.service.ReceptionistService;
import com.org.hospital_management.auth.entity.Role;
import com.org.hospital_management.auth.entity.User;
import com.org.hospital_management.auth.repository.UserRepository;
import com.org.hospital_management.exception.EmailAlreadyExistsException;
import com.org.hospital_management.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class ReceptionistServiceImpl implements ReceptionistService {

    private final ReceptionistRepository receptionistRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public ReceptionistServiceImpl(ReceptionistRepository receptionistRepository,
                                   UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.receptionistRepository = receptionistRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public ReceptionistResponse createReceptionist(ReceptionistRequest request) {

        if(userRepository.existsByEmail(request.getEmail()))
            throw new EmailAlreadyExistsException("Email already exists");
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        String generatedPassword =
                request.getName().replaceAll("\\s+", "") + "@123";
        user.setPassword(passwordEncoder.encode(generatedPassword));
        user.setRole(Role.RECEPTIONIST);
        User savedUser = userRepository.save(user);

        Receptionist receptionist = new Receptionist();
        receptionist.setPhone(request.getPhone());
        receptionist.setAddress(request.getAddress());
        receptionist.setJoiningDate(request.getJoiningDate());
        receptionist.setUser(savedUser);
        Receptionist savedReceptionist = receptionistRepository.save(receptionist);
        return ReceptionistMapper.toResponse(savedReceptionist);
    }

    @Override
    public Page<ReceptionistResponse> getAllReceptionist(int page, int size, String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page,size,sort);
        Page<Receptionist> receptionistPage = receptionistRepository.findAll(pageable);
        return receptionistPage.map(ReceptionistMapper::toResponse);
    }

    @Override
    public ReceptionistResponse getReceptionistById(Long id) {
        Receptionist receptionist = receptionistRepository.findById(id).orElseThrow( () ->
                new ResourceNotFoundException("Receptionist Not Found")
        );

        return ReceptionistMapper.toResponse(receptionist);
    }

    @Override
    public ReceptionistResponse updateReceptionist(Long id, ReceptionistRequest request) {
        Receptionist receptionist = receptionistRepository.findById(id).orElseThrow(()->
            new ResourceNotFoundException("Receptionist not found")
        );
        User user = receptionist.getUser();
        if(!user.getEmail().equals(request.getEmail()) && userRepository.existsByEmail(request.getEmail()))
            throw new EmailAlreadyExistsException("Email Already Exists");
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        User savedUser = userRepository.save(user);

        receptionist.setPhone(request.getPhone());
        receptionist.setAddress(request.getAddress());
        receptionist.setJoiningDate(request.getJoiningDate());
        receptionist.setUser(savedUser);
        Receptionist updatedReceptionist = receptionistRepository.save(receptionist);
        return ReceptionistMapper.toResponse(updatedReceptionist);
    }

    @Override
    public void deleteReceptionist(Long id) {
        Receptionist receptionist = receptionistRepository.findById(id).orElseThrow(()->
                new ResourceNotFoundException("Receptionist not found")
        );
        User user = receptionist.getUser();
        receptionistRepository.delete(receptionist);
        userRepository.delete(user);
    }
}
