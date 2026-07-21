package com.org.hospital_management.Receptionist.Mapper;

import com.org.hospital_management.Receptionist.dto.ReceptionistResponse;
import com.org.hospital_management.Receptionist.entity.Receptionist;

import java.util.List;
import java.util.stream.Collectors;

public class ReceptionistMapper {

    public static ReceptionistResponse toResponse(
            Receptionist receptionist) {

        ReceptionistResponse response =
                new ReceptionistResponse();

        response.setId(receptionist.getId());

        response.setUser_id(
                receptionist.getUser().getId());

        response.setName(
                receptionist.getUser().getName());


        response.setEmail(
                receptionist.getUser().getEmail());

        response.setPhone(
                receptionist.getPhone());

        response.setAddress(
                receptionist.getAddress());

        response.setJoiningDate(
                receptionist.getJoiningDate());

        return response;
    }

    public static List<ReceptionistResponse> toResponseList(
            List<Receptionist> list) {

        return list.stream()
                .map(ReceptionistMapper::toResponse)
                .collect(Collectors.toList());

    }

}