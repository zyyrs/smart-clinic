-- Q19
SHOW TABLES;

-- Q20
SELECT * FROM Patient LIMIT 5;

-- Q21
CALL GetDailyAppointmentReportByDoctor(1, '2025-10-24');

-- Q22
CALL GetDoctorWithMostPatientsByMonth(10, 2025);

-- Q23
CALL GetDoctorWithMostPatientsByYear(2025);
