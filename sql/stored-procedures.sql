DELIMITER $$
CREATE PROCEDURE GetDailyAppointmentReportByDoctor(IN dId BIGINT, IN dDate DATE)
BEGIN
  SELECT a.id, p.name AS patientName, a.appointment_time
  FROM Appointment a
  JOIN Patient p ON a.patient_id = p.id
  WHERE a.doctor_id = dId
    AND DATE(a.appointment_time) = dDate;
END$$

CREATE PROCEDURE GetDoctorWithMostPatientsByMonth(IN m INT, IN y INT)
BEGIN
  SELECT d.id, d.name, COUNT(DISTINCT a.patient_id) AS patientCount
  FROM Appointment a
  JOIN Doctor d ON a.doctor_id = d.id
  WHERE MONTH(a.appointment_time) = m AND YEAR(a.appointment_time) = y
  GROUP BY d.id
  ORDER BY patientCount DESC
  LIMIT 1;
END$$

CREATE PROCEDURE GetDoctorWithMostPatientsByYear(IN y INT)
BEGIN
  SELECT d.id, d.name, COUNT(DISTINCT a.patient_id) AS patientCount
  FROM Appointment a
  JOIN Doctor d ON a.doctor_id = d.id
  WHERE YEAR(a.appointment_time) = y
  GROUP BY d.id
  ORDER BY patientCount DESC
  LIMIT 1;
END$$
DELIMITER ;
