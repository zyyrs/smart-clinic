# Smart Clinic - Demo repo for assignment submission

This repository contains a minimal Spring Boot backend and SQL scripts to satisfy the assignment prompts.
- Backend runs with H2 in-memory by default for easy testing.
- SQL scripts are provided for MySQL and stored procedures.

How to run:
1. Build: mvn -f backend/pom.xml clean package
2. Run: java -jar backend/target/smart-clinic-0.0.1-SNAPSHOT.jar
3. H2 console: http://localhost:8080/h2-console (jdbc:h2:mem:clinicdb)

Files to submit to assignment:
- Link to files in `backend/src/...` for code-based questions.
- `sql/tables.sql`, `sql/stored-procedures.sql` for SQL questions.
- `docs/user-stories.md` for user stories.

