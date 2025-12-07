DROP TABLE IF EXISTS modules;
DROP TABLE IF EXISTS courses;

CREATE TABLE courses (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    instructor VARCHAR(255),
    duration INT
);

CREATE TABLE modules (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    course_id BIGINT NOT NULL,
    title VARCHAR(255) NOT NULL,
    content TEXT,
    order_index INT,
    FOREIGN KEY (course_id) REFERENCES courses(id) ON DELETE CASCADE
);