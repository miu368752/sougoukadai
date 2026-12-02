CREATE DATABASE IF NOT EXISTS task_share_sp1
    CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
USE task_share_sp1;

CREATE TABLE IF NOT EXISTS teams (
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(60) NOT NULL UNIQUE
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS users (
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    display_name VARCHAR(50) NOT NULL,
    email VARCHAR(254) COLLATE utf8mb4_0900_as_ci NOT NULL UNIQUE,
    password_hash VARCHAR(97) CHARACTER SET ascii COLLATE ascii_bin NOT NULL,
    team_id BIGINT NOT NULL,
    CONSTRAINT fk_users_team FOREIGN KEY (team_id) REFERENCES teams(id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS tasks (
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    content VARCHAR(200) NOT NULL,
    due_date DATE NOT NULL,
    status VARCHAR(5) NOT NULL,
    assignee_id BIGINT NOT NULL,
    CONSTRAINT chk_task_status CHECK (status IN ('TODO', 'DOING', 'DONE')),
    CONSTRAINT fk_tasks_assignee FOREIGN KEY (assignee_id) REFERENCES users(id),
    INDEX ix_tasks_assignee_due (assignee_id, due_date, id)
) ENGINE=InnoDB;
