CREATE TABLE app_user (
                          id UUID PRIMARY KEY,
                          username VARCHAR(100) NOT NULL UNIQUE,
                          password VARCHAR(255) NOT NULL,
                          created_at TIMESTAMP NOT NULL
);

CREATE TABLE task (
                      id UUID PRIMARY KEY,
                      title VARCHAR(255) NOT NULL,
                      description TEXT,
                      status VARCHAR(30) NOT NULL,
                      priority VARCHAR(20) NOT NULL,
                      due_date TIMESTAMP,
                      created_at TIMESTAMP NOT NULL,
                      updated_at TIMESTAMP NOT NULL
);