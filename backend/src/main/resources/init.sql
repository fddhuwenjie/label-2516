SET NAMES utf8mb4;
SET CHARACTER SET utf8mb4;

CREATE DATABASE IF NOT EXISTS pet_adoption DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE pet_adoption;

DROP TABLE IF EXISTS adoption_review;
DROP TABLE IF EXISTS visit_record;
DROP TABLE IF EXISTS visit_task;
DROP TABLE IF EXISTS adopt;
DROP TABLE IF EXISTS user_preference;
DROP TABLE IF EXISTS pet;
DROP TABLE IF EXISTS operation_log;
DROP TABLE IF EXISTS user;

CREATE TABLE user (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL COMMENT 'BCrypt加密密码',
    phone VARCHAR(20),
    email VARCHAR(100),
    role TINYINT DEFAULT 0 COMMENT '0:普通用户 1:管理员',
    status TINYINT DEFAULT 1 COMMENT '0:禁用 1:正常',
    register_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '注册时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE user_preference (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL UNIQUE COMMENT '用户ID，唯一索引',
    preferred_breeds VARCHAR(255) COMMENT '偏好品种，逗号分隔多选',
    min_age INT COMMENT '最小年龄',
    max_age INT COMMENT '最大年龄',
    preferred_gender VARCHAR(10) COMMENT '偏好性别',
    preferred_health VARCHAR(100) COMMENT '偏好健康状态',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    UNIQUE KEY uk_user_id (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE pet (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL,
    breed VARCHAR(50),
    age INT,
    gender VARCHAR(10),
    health VARCHAR(100),
    adopt_status TINYINT DEFAULT 0 COMMENT '0:待领养 1:已领养',
    photo VARCHAR(255),
    description TEXT,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    review_count INT DEFAULT 0 COMMENT '总评价数',
    good_review_count INT DEFAULT 0 COMMENT '好评数(评分>=4)',
    good_review_rate DECIMAL(5,2) DEFAULT 0.00 COMMENT '领养好评率(保留两位小数)'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE adopt (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    pet_id INT NOT NULL,
    reason TEXT,
    status TINYINT DEFAULT 0 COMMENT '0:待审核 1:已通过 2:已驳回',
    remark VARCHAR(255),
    apply_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    audit_time DATETIME,
    FOREIGN KEY (user_id) REFERENCES user(id),
    FOREIGN KEY (pet_id) REFERENCES pet(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 操作日志表
CREATE TABLE operation_log (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    username VARCHAR(50),
    operation VARCHAR(50) NOT NULL COMMENT '操作类型',
    module VARCHAR(50) NOT NULL COMMENT '模块',
    detail VARCHAR(500) COMMENT '详细信息',
    ip VARCHAR(50) COMMENT '操作IP',
    status TINYINT DEFAULT 1 COMMENT '0:失败 1:成功',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_user_id (user_id),
    INDEX idx_module (module),
    INDEX idx_create_time (create_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 密码使用BCrypt加密 (cost factor=12)
-- 前端先MD5加密，后端再BCrypt加密
-- admin密码: admin123 -> MD5: 0192023a7bbd73250516f069df18b500 -> BCrypt
-- user密码: 123456 -> MD5: e10adc3949ba59abbe56e057f20f883e -> BCrypt
INSERT INTO user (username, password, phone, email, role, status) VALUES 
('admin', '$2a$12$kHb.BRs1.I41NhFx1BkqwelaP8WVLGca9IALko8Ht.WomPU6cUgOS', '13800000000', 'admin@pet.com', 1, 1);

INSERT INTO user (username, password, phone, email, role, status) VALUES 
('user1', '$2a$12$wawyN/Sp.MLTjuu/XyOBkeS0NnnvQzsCkaZeSJR4eMBl58JmevzSa', '13900000001', 'user1@pet.com', 0, 1),
('user2', '$2a$12$wawyN/Sp.MLTjuu/XyOBkeS0NnnvQzsCkaZeSJR4eMBl58JmevzSa', '13900000002', 'user2@pet.com', 0, 1);

INSERT INTO pet (name, breed, age, gender, health, adopt_status, photo, description) VALUES 
('旺财', '金毛', 2, '公', '健康', 0, '/img/pet1.jpg', '性格温顺，活泼好动的金毛犬，喜欢和人玩耍'),
('咪咪', '波斯猫', 1, '母', '健康', 0, '/img/pet2.jpg', '漂亮的白色波斯猫，性格温柔，喜欢被抚摸'),
('大黄', '德国牧羊犬', 3, '公', '健康', 0, '/img/pet3.jpg', '忠诚聪明的牧羊犬，经过基础训练'),
('小白', '英短', 2, '母', '健康', 0, '/img/pet4.jpg', '安静温顺的英国短毛猫，适合公寓饲养'),
('豆豆', '拉布拉多', 1, '公', '健康', 0, '/img/pet5.jpg', '活泼可爱的拉布拉多幼犬，亲人友善'),
('花花', '暹罗猫', 2, '母', '健康', 0, '/img/pet6.jpg', '聪明好动的暹罗猫，喜欢与人互动'),
('小黑', '柴犬', 1, '公', '健康', 0, '/img/pet7.jpg', '可爱的柴犬，表情丰富，性格独立'),
('橘子', '橘猫', 3, '公', '健康', 0, '/img/pet8.jpg', '胖乎乎的橘猫，性格温和，爱吃爱睡'),
('贝贝', '比熊', 2, '母', '健康', 0, '/img/pet9.jpg', '毛茸茸的比熊犬，活泼可爱不掉毛');

-- 回访任务表
CREATE TABLE visit_task (
    id INT PRIMARY KEY AUTO_INCREMENT,
    adopt_id INT NOT NULL UNIQUE COMMENT '领养申请ID',
    user_id INT NOT NULL COMMENT '领养人ID',
    pet_id INT NOT NULL COMMENT '宠物ID',
    status TINYINT DEFAULT 0 COMMENT '0:待回访 1:已完成',
    expected_visit_date DATE NOT NULL COMMENT '预计回访日期',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (adopt_id) REFERENCES adopt(id),
    FOREIGN KEY (user_id) REFERENCES user(id),
    FOREIGN KEY (pet_id) REFERENCES pet(id),
    INDEX idx_status (status),
    INDEX idx_expected_date (expected_visit_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 回访记录表
CREATE TABLE visit_record (
    id INT PRIMARY KEY AUTO_INCREMENT,
    visit_task_id INT NOT NULL COMMENT '回访任务ID',
    adopt_id INT NOT NULL COMMENT '领养申请ID',
    pet_health VARCHAR(255) COMMENT '宠物健康状况',
    care_score TINYINT COMMENT '领养人照顾情况评分(1-5分)',
    remark TEXT COMMENT '回访备注',
    visit_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '回访时间',
    FOREIGN KEY (visit_task_id) REFERENCES visit_task(id),
    FOREIGN KEY (adopt_id) REFERENCES adopt(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 领养评价表
CREATE TABLE adoption_review (
    id INT PRIMARY KEY AUTO_INCREMENT,
    adopt_id INT NOT NULL UNIQUE COMMENT '领养申请ID',
    user_id INT NOT NULL COMMENT '领养人ID',
    pet_id INT NOT NULL COMMENT '宠物ID',
    score TINYINT NOT NULL COMMENT '评分(1-5分)',
    content TEXT COMMENT '文字评价',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '评价时间',
    FOREIGN KEY (adopt_id) REFERENCES adopt(id),
    FOREIGN KEY (user_id) REFERENCES user(id),
    FOREIGN KEY (pet_id) REFERENCES pet(id),
    UNIQUE KEY uk_adopt_id (adopt_id),
    INDEX idx_score (score),
    INDEX idx_create_time (create_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
