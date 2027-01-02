package com.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.User;
import com.repo.UserRepository;
import com.service.UserService;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	UserRepository userRepo;

	@Override
	public User saveUeser(User user) {
		return userRepo.save(user);
	}

	@Override
	public User getUserById(Long Id) {
		return userRepo.findById(Id).get();
	}

	@Override
	public User getUserByEmail(String email) {
		return userRepo.findByEmail(email);
	}

	@Override
	public List<User> getAllUsers() {
		return userRepo.findAll();
	}

	@Override
	public boolean emailExists(String email) {
		return userRepo.existsByEmail(email);
	}

	@Override
	public void deleteUser(Long id) {
		userRepo.deleteById(id);
	}

	@Override
	public User getUserByGoogleId(String googleId) {
		return userRepo.findByGoogleId(googleId);
	}

}
