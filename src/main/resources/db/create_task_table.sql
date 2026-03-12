CREATE TABLE task (
    id BIGSERIAL PRIMARY KEY,
    inventory_id BIGINT NOT NULL,
    task_name VARCHAR(200) NOT NULL,
    task_status VARCHAR(20) NOT NULL,
    start_time TIMESTAMP NOT NULL,
    end_time TIMESTAMP NOT NULL,
    target_students TEXT,
    school_year VARCHAR(20) NOT NULL,
    semester VARCHAR(20) NOT NULL,
    task_level VARCHAR(20) NOT NULL,
    description TEXT,
    creator_id BIGINT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (inventory_id) REFERENCES inventory(id)
);

CREATE INDEX idx_task_inventory_id ON task(inventory_id);
CREATE INDEX idx_task_level ON task(task_level);
CREATE INDEX idx_task_school_year ON task(school_year);
CREATE INDEX idx_task_semester ON task(semester);
CREATE INDEX idx_task_status ON task(task_status);
