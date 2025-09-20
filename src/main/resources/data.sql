--  Insert one organization
INSERT INTO organization (id, company_name, address, city, email, website, account_manager_id, status)
VALUES (1, 'Tech Solutions Pvt Ltd', '123 Main Street', 'Noida', 'contact@techsolutions.com',
        'www.techsolutions.com', NULL, 'ACTIVE');
INSERT INTO organization (id, company_name, address, city, email, website, account_manager_id, status)
VALUES (1, 'TechVech Solutions Pvt Ltd', '12 Main Street', 'Gurgaon', 'contact@techvechsolutions.com',
        'www.techvechsolutions.com', NULL, 'ACTIVE');

--  Insert one user linked to the organization
INSERT INTO users (id, username, email, password_hash, first_name, last_name, role, organization_id)
VALUES (1, 'admin@techsolutions.com', 'admin@techsolutions.com',
        '$2a$10$N0310s7B.97vV9v5g4h8l.oY9o.2zX7t.V0k5.N9U.p1u9u.9V1/m',
        'Vineet', 'Kumar', 'ORGADMIN', 1);


--  Insert a skill
INSERT INTO skill (id, name, category)
VALUES (1, 'Java', 'Programming Language');

--  Insert one job for the organization
INSERT INTO job (id, title, description, required_skills, experience_level, status, organization_id)
VALUES (1, 'Senior Java Developer', 'Responsible for building scalable backend services.',
        'Java, Spring Boot, Microservices', 'SENIOR', 'OPEN', 1);

--  Link job to skill (JobSkill table)
INSERT INTO job_skill (id, required_skill_level, job_id, skill_id)
VALUES (1, 'EXPERT', 1, 1);

--  Insert one candidate for the same organization
INSERT INTO candidate (id, first_name, last_name, email, phone_number, resume_url, primary_skills, total_experience, current_location, preferred_location, organization_id)
VALUES (1, 'Jane', 'Doe', 'jane.doe@techsolutions.com', '9876543210',
        'http://resumes.com/jane_doe.pdf', 'Java, Spring Boot', 3.50,
        'Noida', 'Bangalore', 1);

--  Link candidate to skill (CandidateSkill table)
INSERT INTO candidate_skill (id, candidate_id, skill_id, proficiency_level)
VALUES (1, 1, 1, 'ADVANCED');
