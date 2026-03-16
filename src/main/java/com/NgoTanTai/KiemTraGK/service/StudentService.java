package com.NgoTanTai.KiemTraGK.service;

import com.NgoTanTai.KiemTraGK.entity.Role;
import com.NgoTanTai.KiemTraGK.entity.Student;
import com.NgoTanTai.KiemTraGK.repository.RoleRepository;
import com.NgoTanTai.KiemTraGK.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private RoleRepository roleRepository;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public void registerStudent(Student student) {
        // Mã hóa mật khẩu
        student.setPassword(passwordEncoder.encode(student.getPassword()));

        // Gán quyền mặc định là STUDENT
        Role role = roleRepository.findByName("STUDENT");
        Set<Role> roles = new HashSet<>();
        roles.add(role);
        student.setRoles(roles);

        studentRepository.save(student);
    }
}