-- =============================================
-- 宿舍管理系统 数据库初始化脚本
-- 数据库: MySQL 8.x
-- 数据库名: dormitory
-- =============================================

-- 1. 创建数据库
CREATE DATABASE IF NOT EXISTS `dormitory`
  DEFAULT CHARACTER SET utf8mb4
  COLLATE utf8mb4_general_ci;

USE `dormitory`;

-- =============================================
-- 2. 系统管理员表
-- =============================================
DROP TABLE IF EXISTS `admin`;
CREATE TABLE `admin` (
  `username`  VARCHAR(50) NOT NULL COMMENT '管理员账号',
  `password`  VARCHAR(100) NOT NULL COMMENT '密码',
  `name`      VARCHAR(50) DEFAULT NULL COMMENT '姓名',
  `gender`    VARCHAR(10) DEFAULT NULL COMMENT '性别',
  `age`       INT DEFAULT NULL COMMENT '年龄',
  `phone_num` VARCHAR(20) DEFAULT NULL COMMENT '手机号',
  `email`     VARCHAR(50) DEFAULT NULL COMMENT '邮箱',
  `avatar`    VARCHAR(255) DEFAULT NULL COMMENT '头像',
  PRIMARY KEY (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统管理员表';

-- 默认管理员账号 admin / admin
INSERT INTO `admin` VALUES ('admin', 'admin', '系统管理员', '男', 30, '13800000000', 'admin@qq.com', NULL);

-- =============================================
-- 3. 学生表
-- =============================================
DROP TABLE IF EXISTS `student`;
CREATE TABLE `student` (
  `username`  VARCHAR(50) NOT NULL COMMENT '学号/登录账号',
  `password`  VARCHAR(100) NOT NULL COMMENT '密码',
  `name`      VARCHAR(50) DEFAULT NULL COMMENT '姓名',
  `age`       INT DEFAULT NULL COMMENT '年龄',
  `gender`    VARCHAR(10) DEFAULT NULL COMMENT '性别',
  `phone_num` VARCHAR(20) DEFAULT NULL COMMENT '手机号',
  `email`     VARCHAR(50) DEFAULT NULL COMMENT '邮箱',
  `avatar`    VARCHAR(255) DEFAULT NULL COMMENT '头像',
  PRIMARY KEY (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学生表';

-- 测试学生账号
INSERT INTO `student` VALUES ('2021001', '123456', '张三', 20, '男', '13900000001', 'zhangsan@qq.com', NULL);
INSERT INTO `student` VALUES ('2021002', '123456', '李四', 21, '女', '13900000002', 'lisi@qq.com', NULL);

-- =============================================
-- 4. 宿舍管理员表
-- =============================================
DROP TABLE IF EXISTS `dorm_manager`;
CREATE TABLE `dorm_manager` (
  `username`     VARCHAR(50) NOT NULL COMMENT '管理员账号',
  `password`     VARCHAR(100) NOT NULL COMMENT '密码',
  `dormbuild_id` INT DEFAULT NULL COMMENT '所属宿舍楼ID',
  `name`         VARCHAR(50) DEFAULT NULL COMMENT '姓名',
  `gender`       VARCHAR(10) DEFAULT NULL COMMENT '性别',
  `age`          INT DEFAULT NULL COMMENT '年龄',
  `phone_num`    VARCHAR(20) DEFAULT NULL COMMENT '手机号',
  `email`        VARCHAR(50) DEFAULT NULL COMMENT '邮箱',
  `avatar`       VARCHAR(255) DEFAULT NULL COMMENT '头像',
  PRIMARY KEY (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='宿舍管理员表';

-- 测试宿管账号
INSERT INTO `dorm_manager` VALUES ('manager1', '123456', 1, '王宿管', '女', 35, '13800000010', 'manager1@qq.com', NULL);

-- =============================================
-- 5. 宿舍楼表
-- =============================================
DROP TABLE IF EXISTS `dorm_build`;
CREATE TABLE `dorm_build` (
  `id`              INT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `dormbuild_id`    INT DEFAULT NULL COMMENT '宿舍楼编号',
  `dormbuild_name`  VARCHAR(100) DEFAULT NULL COMMENT '宿舍楼名称',
  `dormbuild_detail` VARCHAR(255) DEFAULT NULL COMMENT '宿舍楼描述',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='宿舍楼表';

-- 测试数据
INSERT INTO `dorm_build` VALUES (1, 1, '1号宿舍楼', '男生宿舍楼');
INSERT INTO `dorm_build` VALUES (2, 2, '2号宿舍楼', '女生宿舍楼');
INSERT INTO `dorm_build` VALUES (3, 3, '3号宿舍楼', '研究生宿舍楼');

-- =============================================
-- 6. 宿舍房间表
-- =============================================
DROP TABLE IF EXISTS `dorm_room`;
CREATE TABLE `dorm_room` (
  `dormroom_id`      INT NOT NULL COMMENT '房间ID',
  `dormbuild_id`     INT DEFAULT NULL COMMENT '所属宿舍楼ID',
  `floor_num`        INT DEFAULT NULL COMMENT '楼层',
  `max_capacity`     INT DEFAULT 4 COMMENT '最大容量',
  `current_capacity` INT DEFAULT 0 COMMENT '当前入住人数',
  `first_bed`        VARCHAR(50) DEFAULT NULL COMMENT '1号床位(学号)',
  `second_bed`       VARCHAR(50) DEFAULT NULL COMMENT '2号床位(学号)',
  `third_bed`        VARCHAR(50) DEFAULT NULL COMMENT '3号床位(学号)',
  `fourth_bed`       VARCHAR(50) DEFAULT NULL COMMENT '4号床位(学号)',
  PRIMARY KEY (`dormroom_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='宿舍房间表';

-- 测试数据：1号楼的房间
INSERT INTO `dorm_room` VALUES (101, 1, 1, 4, 2, '2021001', '2021002', NULL, NULL);
INSERT INTO `dorm_room` VALUES (102, 1, 1, 4, 0, NULL, NULL, NULL, NULL);
INSERT INTO `dorm_room` VALUES (201, 2, 2, 4, 0, NULL, NULL, NULL, NULL);
INSERT INTO `dorm_room` VALUES (202, 2, 2, 4, 0, NULL, NULL, NULL, NULL);

-- =============================================
-- 7. 调宿申请表
-- =============================================
DROP TABLE IF EXISTS `adjust_room`;
CREATE TABLE `adjust_room` (
  `id`             INT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `username`       VARCHAR(50) DEFAULT NULL COMMENT '申请人学号',
  `name`           VARCHAR(50) DEFAULT NULL COMMENT '申请人姓名',
  `currentroom_id` INT DEFAULT NULL COMMENT '当前房间ID',
  `currentbed_id`  INT DEFAULT NULL COMMENT '当前床位号(1-4)',
  `towardsroom_id` INT DEFAULT NULL COMMENT '目标房间ID',
  `towardsbed_id`  INT DEFAULT NULL COMMENT '目标床位号(1-4)',
  `state`          VARCHAR(20) DEFAULT '待审核' COMMENT '状态(待审核/已通过/已拒绝)',
  `apply_time`     VARCHAR(50) DEFAULT NULL COMMENT '申请时间',
  `finish_time`    VARCHAR(50) DEFAULT NULL COMMENT '处理时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='调宿申请表';

-- =============================================
-- 8. 报修单表
-- =============================================
DROP TABLE IF EXISTS `repair`;
CREATE TABLE `repair` (
  `id`               INT NOT NULL COMMENT '报修单ID',
  `repairer`         VARCHAR(50) DEFAULT NULL COMMENT '报修人',
  `dormbuild_id`     INT DEFAULT NULL COMMENT '宿舍楼ID',
  `dormroom_id`      INT DEFAULT NULL COMMENT '房间ID',
  `title`            VARCHAR(100) DEFAULT NULL COMMENT '报修标题',
  `content`          TEXT DEFAULT NULL COMMENT '报修内容',
  `state`            VARCHAR(20) DEFAULT '未处理' COMMENT '状态(未处理/已处理)',
  `order_buildtime`  VARCHAR(50) DEFAULT NULL COMMENT '报修时间',
  `order_finishtime` VARCHAR(50) DEFAULT NULL COMMENT '完成时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='报修单表';

-- =============================================
-- 9. 卫生检查表
-- =============================================
DROP TABLE IF EXISTS `dorm_check`;
CREATE TABLE `dorm_check` (
  `id`           INT NOT NULL COMMENT '检查记录ID',
  `operatorName` VARCHAR(50) DEFAULT NULL COMMENT '检查人',
  `roomid`       INT DEFAULT NULL COMMENT '房间ID',
  `grade`        VARCHAR(20) DEFAULT NULL COMMENT '评分等级',
  `reason`       VARCHAR(255) DEFAULT NULL COMMENT '扣分/备注原因',
  `date`         VARCHAR(50) DEFAULT NULL COMMENT '检查日期',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='卫生检查表';

-- =============================================
-- 10. 公告表
-- =============================================
DROP TABLE IF EXISTS `notice`;
CREATE TABLE `notice` (
  `id`           INT NOT NULL AUTO_INCREMENT COMMENT '公告ID',
  `title`        VARCHAR(100) DEFAULT NULL COMMENT '公告标题',
  `content`      TEXT DEFAULT NULL COMMENT '公告内容',
  `author`       VARCHAR(50) DEFAULT NULL COMMENT '发布人',
  `release_time` VARCHAR(50) DEFAULT NULL COMMENT '发布时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='公告表';

-- 测试公告
INSERT INTO `notice` VALUES (1, '欢迎使用宿舍管理系统', '各位同学好，宿舍管理系统已上线，请及时查看宿舍分配情况。', '系统管理员', '2024-01-01 12:00:00');

-- =============================================
-- 11. 电费表
-- =============================================
DROP TABLE IF EXISTS `dorm_electric`;
CREATE TABLE `dorm_electric` (
  `id`           INT NOT NULL COMMENT '记录ID',
  `operatorName` VARCHAR(50) DEFAULT NULL COMMENT '操作人',
  `roomid`       INT DEFAULT NULL COMMENT '房间ID',
  `type`         VARCHAR(20) DEFAULT NULL COMMENT '类型(充值/扣费)',
  `money`        DOUBLE DEFAULT 0 COMMENT '金额',
  `date`         VARCHAR(50) DEFAULT NULL COMMENT '日期',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='电费表';

-- =============================================
-- 12. 水费表
-- =============================================
DROP TABLE IF EXISTS `dorm_water`;
CREATE TABLE `dorm_water` (
  `id`           INT NOT NULL COMMENT '记录ID',
  `operatorName` VARCHAR(50) DEFAULT NULL COMMENT '操作人',
  `roomid`       INT DEFAULT NULL COMMENT '房间ID',
  `type`         VARCHAR(20) DEFAULT NULL COMMENT '类型(充值/扣费)',
  `money`        DOUBLE DEFAULT 0 COMMENT '金额',
  `date`         VARCHAR(50) DEFAULT NULL COMMENT '日期',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='水费表';

-- =============================================
-- 13. 访客表
-- =============================================
DROP TABLE IF EXISTS `visitor`;
CREATE TABLE `visitor` (
  `id`          INT NOT NULL AUTO_INCREMENT COMMENT '访客ID',
  `name`        VARCHAR(50) DEFAULT NULL COMMENT '访客姓名',
  `gender`      VARCHAR(10) DEFAULT NULL COMMENT '性别',
  `phone_num`   VARCHAR(20) DEFAULT NULL COMMENT '手机号',
  `origin_city` VARCHAR(50) DEFAULT NULL COMMENT '来源城市',
  `visit_time`  VARCHAR(50) DEFAULT NULL COMMENT '访问时间',
  `content`     VARCHAR(255) DEFAULT NULL COMMENT '访问事由',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='访客表';


-- =============================================
-- 14. 失物招领表
-- =============================================
DROP TABLE IF EXISTS `lost_found`;
CREATE TABLE `lost_found` (
  `id`          INT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `item_name`   VARCHAR(100) NOT NULL COMMENT '物品名称',
  `type`        VARCHAR(20)  NOT NULL COMMENT '类型：lost-失物, found-招领',
  `description` VARCHAR(500) DEFAULT NULL COMMENT '物品描述',
  `location`    VARCHAR(200) DEFAULT NULL COMMENT '拾到/遗失地点',
  `username`    VARCHAR(50)  NOT NULL COMMENT '登记人账号',
  `real_name`   VARCHAR(50)  DEFAULT NULL COMMENT '登记人姓名',
  `phone`       VARCHAR(20)  DEFAULT NULL COMMENT '联系电话',
  `status`      VARCHAR(20)  DEFAULT 'pending' COMMENT '状态：pending-待处理, claimed-已认领, closed-已关闭',
  `create_time` VARCHAR(50)  DEFAULT NULL COMMENT '登记时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='失物招领表';
