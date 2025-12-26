package com.CN.Gym.service;

import com.CN.Gym.dto.GymDto;
import com.CN.Gym.exception.GymNotFoundException;
import com.CN.Gym.exception.UserNotFoundException;
import com.CN.Gym.model.Gym;
import com.CN.Gym.model.User;
import com.CN.Gym.repository.GymRepository;
import com.CN.Gym.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class GymService {

    @Autowired
    private GymRepository gymRepository;

    @Autowired
    private UserRepository userRepository;

    @Transactional(readOnly = true)
    public List<Gym> getAllGyms() {
        return gymRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Gym getGymById(Long id) {
        return gymRepository.findById(id)
                .orElseThrow(() -> new GymNotFoundException("Gym not found with id: " + id));
    }

    public void deleteGymById(Long id) {
        if (!gymRepository.existsById(id)) {
            throw new GymNotFoundException("Gym not found with id: " + id);
        }
        gymRepository.deleteById(id);
    }

    public void updateGym(GymDto gymDto, Long id) {
        Gym gym = gymRepository.findById(id)
                .orElseThrow(() -> new GymNotFoundException("Gym not found with id: " + id));
        if (gymDto.getName() != null)
            gym.setName(gymDto.getName());
        if (gymDto.getAddress() != null)
            gym.setAddress(gymDto.getAddress());
        if (gymDto.getContactNo() != null)
            gym.setContactNo(gymDto.getContactNo());
        if (gymDto.getMembershipPlans() != null)
            gym.setMembershipPlans(gymDto.getMembershipPlans());
        if (gymDto.getFacilities() != null)
            gym.setFacilities(gymDto.getFacilities());
        gymRepository.save(gym);
    }

    public void createGym(GymDto gymDto) {
        Gym gym = Gym.builder()
                .name(gymDto.getName())
                .address(gymDto.getAddress())
                .contactNo(gymDto.getContactNo())
                .membershipPlans(gymDto.getMembershipPlans())
                .facilities(gymDto.getFacilities())
                .build();
        gymRepository.save(gym);
    }

    public Gym addMember(Long userId, Long gymId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));
    
        Gym gym = gymRepository.findById(gymId)
                .orElseThrow(() -> new GymNotFoundException("Gym not found with id: " + gymId));
    
        user.setGym(gym);
        gym.getMembers().add(user);
    
        Gym savedGym = gymRepository.save(gym);
    
        // 🔥 FORCE initialization (THIS LINE FIXES THE TEST)
        savedGym.getMembers().size();
    
        return savedGym;
    }
    

    public Gym deleteMember(Long userId, Long gymId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));
    
        Gym gym = gymRepository.findById(gymId)
                .orElseThrow(() -> new GymNotFoundException("Gym not found with id: " + gymId));
    
        gym.getMembers().remove(user);
        user.setGym(null);
    
        Gym savedGym = gymRepository.save(gym);
    
        // 🔥 FORCE initialization
        savedGym.getMembers().size();
    
        return savedGym;
    }
    

}
