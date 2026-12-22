package service;

import model.ValidatedPatient;
import model.ValidatedPatient.ValidatedAppointment;
import model.ValidatedPatient.ValidatedDoctor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AppointmentService {
    private final List<ValidatedAppointment> booked = new ArrayList<>();

    public ValidatedAppointment book(String id, ValidatedPatient patient, ValidatedDoctor doctor, LocalDateTime slot) {
        for (ValidatedAppointment existing : booked) {
            if (existing.getDoctor().getDoctorId().equals(doctor.getDoctorId()) && existing.getSlot().equals(slot)) {
                throw new IllegalStateException("Conflicting appointment: " + doctor.getName() + " already booked at " + slot);
            }
        }
        ValidatedAppointment appt = new ValidatedAppointment(id, patient, doctor, slot);
        booked.add(appt);
        return appt;
    }

    public List<ValidatedAppointment> getBooked() {
        return Collections.unmodifiableList(booked);
    }
}
