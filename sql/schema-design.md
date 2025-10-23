# Schema design (MySQL)

Tables:
- Doctor (id, name, specialty)
- Patient (id, name, email, phoneNumber)
- Appointment (id, doctor_id FK, patient_id FK, appointment_time)
- Prescription (id, appointment_id FK, content)

See tables.sql and stored-procedures.sql for DDL and procedures.
