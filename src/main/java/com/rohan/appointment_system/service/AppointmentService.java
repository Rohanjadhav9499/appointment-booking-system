package com.rohan.appointment_system.service;

import com.rohan.appointment_system.entity.Appointment;
import com.rohan.appointment_system.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    public Appointment saveAppointment(Appointment appointment) {

        return appointmentRepository.save(appointment);
    }
    public List<Appointment> getAllAppointments() {

        return appointmentRepository.findAll();
    }
    public void deleteAppointment(Long id) {

        appointmentRepository.deleteById(id);
    }
    public Appointment updateAppointment(
            Long id,
            Appointment updatedAppointment) {

        Appointment appointment =
                appointmentRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Appointment Not Found"));

        appointment.setPatientName(
                updatedAppointment.getPatientName());

        appointment.setDoctorName(
                updatedAppointment.getDoctorName());

        appointment.setAppointmentDate(
                updatedAppointment.getAppointmentDate());

        appointment.setTimeSlot(
                updatedAppointment.getTimeSlot());

        return appointmentRepository.save(appointment);
    }
}