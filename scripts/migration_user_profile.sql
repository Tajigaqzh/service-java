ALTER TABLE sys_user
    ADD COLUMN avatar_url VARCHAR(512) NULL COMMENT 'Avatar URL' AFTER nickname,
    ADD COLUMN gender TINYINT NULL COMMENT 'Gender: 0 unknown, 1 male, 2 female' AFTER avatar_url;
