CREATE DATABASE IF NOT EXISTS lightlife DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE lightlife;

-- 用户表
CREATE TABLE `user` (
                        `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '用户ID',
                        `username` VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
                        `password` VARCHAR(255) NOT NULL COMMENT '密码（加密）',
                        `nickname` VARCHAR(50) COMMENT '昵称',
                        `phone` VARCHAR(20) COMMENT '手机号',
                        `avatar` VARCHAR(255) COMMENT '头像URL',
                        `role` VARCHAR(20) DEFAULT 'user' COMMENT '角色：admin-管理员，user-普通用户',
                        `height` DECIMAL(5,1) COMMENT '身高(cm)',
                        `target_weight` DECIMAL(5,1) COMMENT '目标体重(kg)',
                        `waist` DECIMAL(5,1) COMMENT '腰围(cm)',
                        `hip` DECIMAL(5,1) COMMENT '臀围(cm)',
                        `thigh` DECIMAL(5,1) COMMENT '大腿围(cm)',
                        `arm` DECIMAL(5,1) COMMENT '手臂围(cm)',
                        `status` TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-正常',
                        `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                        `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                        INDEX idx_username (`username`),
                        INDEX idx_phone (`phone`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 账目表
CREATE TABLE `bill` (
                        `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '账目ID',
                        `user_id` BIGINT NOT NULL COMMENT '用户ID',
                        `amount` DECIMAL(10,2) NOT NULL COMMENT '金额',
                        `type` TINYINT NOT NULL COMMENT '类型：0-支出，1-收入',
                        `category_id` BIGINT COMMENT '分类ID',
                        `category_name` VARCHAR(50) COMMENT '分类名称',
                        `remark` VARCHAR(255) COMMENT '备注',
                        `date` DATE NOT NULL COMMENT '日期',
                        `asset_id` BIGINT COMMENT '资产ID',
                        `image_url` VARCHAR(255) COMMENT '图片URL',
                        `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                        `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                        INDEX idx_user_date (`user_id`, `date`),
                        INDEX idx_category (`category_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='账目表';

-- 分类表
CREATE TABLE `category` (
                            `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '分类ID',
                            `name` VARCHAR(50) NOT NULL COMMENT '分类名称',
                            `icon` VARCHAR(50) COMMENT '图标',
                            `type` TINYINT NOT NULL COMMENT '类型：0-支出，1-收入',
                            `user_id` BIGINT COMMENT '用户ID（NULL为系统默认）',
                            `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                            INDEX idx_type (`type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='分类表';

-- 资产表
CREATE TABLE `asset` (
                         `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '资产ID',
                         `user_id` BIGINT NOT NULL COMMENT '用户ID',
                         `name` VARCHAR(50) NOT NULL COMMENT '资产名称',
                         `icon` VARCHAR(50) COMMENT '图标',
                         `balance` DECIMAL(10,2) DEFAULT 0 COMMENT '余额',
                         `type` TINYINT COMMENT '类型：0-现金，1-银行卡，2-支付宝，3-微信',
                         `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                         `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                         INDEX idx_user (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='资产表';

-- 体重记录表
CREATE TABLE `weight_record` (
                                 `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '记录ID',
                                 `user_id` BIGINT NOT NULL COMMENT '用户ID',
                                 `date` DATE NOT NULL COMMENT '日期',
                                 `weight` DECIMAL(5,1) NOT NULL COMMENT '体重(kg)',
                                 `bmi` DECIMAL(5,1) COMMENT 'BMI',
                                 `waist` DECIMAL(5,1) COMMENT '腰围(cm)',
                                 `hip` DECIMAL(5,1) COMMENT '臀围(cm)',
                                 `thigh` DECIMAL(5,1) COMMENT '大腿围(cm)',
                                 `arm` DECIMAL(5,1) COMMENT '臂围(cm)',
                                 `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                 `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                                 INDEX idx_user_date (`user_id`, `date`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='体重记录表';

-- 饮食记录表
CREATE TABLE `food_record` (
                               `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '记录ID',
                               `user_id` BIGINT NOT NULL COMMENT '用户ID',
                               `date` DATE NOT NULL COMMENT '日期',
                               `meal_type` TINYINT NOT NULL COMMENT '餐次：0-早餐，1-午餐，2-晚餐，3-加餐',
                               `food_name` VARCHAR(100) NOT NULL COMMENT '食物名称',
                               `portion` VARCHAR(50) COMMENT '份量',
                               `calories` INT COMMENT '热量(kcal)',
                               `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                               `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                               INDEX idx_user_date (`user_id`, `date`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='饮食记录表';

-- 饮食预设表
CREATE TABLE `diet_preset` (
                               `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '预设ID',
                               `user_id` BIGINT NOT NULL COMMENT '用户ID',
                               `name` VARCHAR(100) NOT NULL COMMENT '预设名称',
                               `foods` TEXT COMMENT '食材清单',
                               `total_calories` INT COMMENT '总热量(kcal)',
                               `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                               `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                               INDEX idx_user (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='饮食预设表';

-- 待办事项表
CREATE TABLE `todo` (
                        `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '待办ID',
                        `user_id` BIGINT NOT NULL COMMENT '用户ID',
                        `title` VARCHAR(200) NOT NULL COMMENT '待办事项',
                        `deadline` DATETIME COMMENT '截止时间',
                        `is_completed` TINYINT DEFAULT 0 COMMENT '是否完成：0-未完成，1-已完成',
                        `repeat_type` VARCHAR(20) DEFAULT 'none' COMMENT '重复规则：none/daily/weekly/monthly',
                        `reminder` TINYINT DEFAULT 0 COMMENT '提醒开关：0-关闭，1-开启',
                        `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                        `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                        INDEX idx_user (`user_id`),
                        INDEX idx_deadline (`deadline`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='待办事项表';

-- 倒数日表
CREATE TABLE `countdown` (
                             `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '倒数日ID',
                             `user_id` BIGINT NOT NULL COMMENT '用户ID',
                             `event_name` VARCHAR(100) NOT NULL COMMENT '事件名称',
                             `target_date` DATE NOT NULL COMMENT '目标日期',
                             `repeat_type` VARCHAR(20) DEFAULT 'none' COMMENT '重复类型：none-不重复，days-按天，months-按月，years-按年',
                             `repeat_interval` INT DEFAULT 1 COMMENT '重复间隔：如每3天、每2月、每1年',
                             `reminder` TINYINT DEFAULT 0 COMMENT '提醒开关：0-关闭，1-开启',
                             `is_pinned` TINYINT DEFAULT 0 COMMENT '是否置顶：0-否，1-是',
                             `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                             `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                             INDEX idx_user (`user_id`),
                             INDEX idx_target_date (`target_date`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='倒数日表';

-- 用户模块权限表
CREATE TABLE `user_module_permission` (
                                          `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
                                          `user_id` BIGINT NOT NULL COMMENT '用户ID',
                                          `module_code` VARCHAR(50) NOT NULL COMMENT '模块代码',
                                          `is_enabled` TINYINT DEFAULT 1 COMMENT '是否启用：0-禁用，1-启用',
                                          `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
                                          `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                                          UNIQUE KEY uk_user_module (`user_id`, `module_code`),
                                          INDEX idx_user (`user_id`)
) COMMENT='用户模块权限表';

-- 插入默认分类数据
INSERT INTO `category` (`name`, `icon`, `type`) VALUES
                                                    ('餐饮', 'ic_food', 0),
                                                    ('交通', 'ic_transport', 0),
                                                    ('购物', 'ic_shopping', 0),
                                                    ('娱乐', 'ic_entertainment', 0),
                                                    ('居住', 'ic_house', 0),
                                                    ('医疗', 'ic_medical', 0),
                                                    ('教育', 'ic_education', 0),
                                                    ('其他', 'ic_other', 0),
                                                    ('工资', 'ic_salary', 1),
                                                    ('奖金', 'ic_bonus', 1),
                                                    ('理财', 'ic_investment', 1),
                                                    ('兼职', 'ic_parttime', 1);

-- 插入测试用户（密码：123456，已加密）
INSERT INTO `user` (`username`, `password`, `nickname`, `phone`, `role`, `status`) VALUES
                                                                                       ('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', '管理员', '13800138000', 'admin', 1),
                                                                                       ('user1', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', '小夏', '13800138001', 'user', 1);

-- 为 admin 用户初始化所有模块权限
INSERT INTO `user_module_permission` (`user_id`, `module_code`, `is_enabled`) VALUES
                                                                                  (1, 'dashboard', 1),
                                                                                  (1, 'bill', 1),
                                                                                  (1, 'body', 1),
                                                                                  (1, 'calendar', 1),
                                                                                  (1, 'user', 1);

-- 为 user1 用户初始化部分模块权限（无用户管理权限）
INSERT INTO `user_module_permission` (`user_id`, `module_code`, `is_enabled`) VALUES
                                                                                  (2, 'dashboard', 1),
                                                                                  (2, 'bill', 1),
                                                                                  (2, 'body', 1),
                                                                                  (2, 'calendar', 1),
                                                                                  (2, 'user', 0);
