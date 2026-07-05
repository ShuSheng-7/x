CREATE DATABASE IF NOT EXISTS xiao DEFAULT CHARSET utf8mb4;
USE xiao;

DROP TABLE IF EXISTS t_user_role;
DROP TABLE IF EXISTS t_user;
DROP TABLE IF EXISTS t_role;
DROP TABLE IF EXISTS product;
DROP TABLE IF EXISTS category;
DROP TABLE IF EXISTS operation_log;
DROP TABLE IF EXISTS `order`;

CREATE TABLE t_user (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(200) NOT NULL COMMENT '登录账号',
    password VARCHAR(200) NOT NULL COMMENT '登录密码',
    active INT(1) DEFAULT 1 COMMENT '1可用，0不可用'
) ENGINE=InnoDB DEFAULT CHARSET utf8mb4 COMMENT='用户表';

CREATE TABLE t_role (
    id INT AUTO_INCREMENT PRIMARY KEY,
    role VARCHAR(200) COMMENT '角色名'
) ENGINE=InnoDB DEFAULT CHARSET utf8mb4 COMMENT='角色表';

CREATE TABLE t_user_role (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    role_id INT
) ENGINE=InnoDB DEFAULT CHARSET utf8mb4 COMMENT='用户角色关联表';

CREATE TABLE category (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL COMMENT '分类名称',
    descp VARCHAR(500) COMMENT '分类描述'
) ENGINE=InnoDB DEFAULT CHARSET utf8mb4 COMMENT='商品分类表';

CREATE TABLE product (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL COMMENT '商品名称',
    photo_url VARCHAR(500) COMMENT '商品图片URL',
    price DOUBLE COMMENT '商品价格',
    descp VARCHAR(500) COMMENT '商品描述',
    release_date DATE COMMENT '发布日期',
    cat_id INT COMMENT '分类ID'
) ENGINE=InnoDB DEFAULT CHARSET utf8mb4 COMMENT='商品详情表';

CREATE TABLE operation_log (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL COMMENT '操作用户',
    operation VARCHAR(200) NOT NULL COMMENT '操作类型',
    module VARCHAR(100) COMMENT '操作模块',
    detail VARCHAR(500) COMMENT '操作详情',
    ip VARCHAR(50) COMMENT '操作IP',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '操作时间'
) ENGINE=InnoDB DEFAULT CHARSET utf8mb4 COMMENT='操作日志表';

CREATE TABLE `order` (
    id INT AUTO_INCREMENT PRIMARY KEY,
    order_no VARCHAR(64) NOT NULL COMMENT '订单编号',
    product_id INT COMMENT '商品ID',
    product_name VARCHAR(100) COMMENT '商品名称',
    category VARCHAR(100) COMMENT '商品分类',
    price DOUBLE COMMENT '商品单价',
    quantity INT DEFAULT 1 COMMENT '购买数量',
    total_price DOUBLE COMMENT '订单总金额',
    status VARCHAR(20) DEFAULT '已完成' COMMENT '订单状态',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) ENGINE=InnoDB DEFAULT CHARSET utf8mb4 COMMENT='订单表';

INSERT INTO t_user (username, password, active) VALUES ('admin', '123456', 1), ('bob', '123456', 1);
INSERT INTO t_role (role) VALUES ('ROLE_admin'), ('ROLE_normal');
INSERT INTO t_user_role (user_id, role_id) VALUES (1, 1), (2, 2);

INSERT INTO category (name, descp) VALUES
('数码电子', '手机、电脑等3C数码产品'),
('图书教材', '各类学习与课外阅读书籍'),
('生活居家', '日常居家必备好物');

INSERT INTO product (name, photo_url, price, descp, release_date, cat_id) VALUES
('高性能轻薄本', '/img/p1.jpg', 5999.0, '适合办公和学习的轻薄笔记本，续航超长', '2024-02-15', 1),
('Spring Boot实战', '/img/p2.jpg', 69.0, '企业级开发权威指南，快速上手Web应用', '2024-04-20', 2),
('MyBatis底层原理', '/img/p3.jpg', 59.0, '深入理解持久层框架，掌握动态SQL技术', '2024-05-01', 2),
('纯棉亲肤毛巾', '/img/p4.jpg', 29.9, '100%纯棉，柔软亲肤，不掉毛', '2024-03-10', 3),
('无线降噪耳机', '/img/p5.jpg', 499.0, '深度降噪，沉浸式音质体验', '2024-06-01', 1);

INSERT INTO `order` (order_no, product_id, product_name, category, price, quantity, total_price, status, create_time) VALUES
('ORD20240701001', 1, '高性能轻薄本', '数码电子', 5999.00, 1, 5999.00, '已完成', '2024-07-01 09:30:00'),
('ORD20240701002', 2, 'Spring Boot实战', '图书教材', 69.00, 3, 207.00, '已完成', '2024-07-01 10:15:00'),
('ORD20240702001', 5, '无线降噪耳机', '数码电子', 499.00, 2, 998.00, '已发货', '2024-07-02 14:20:00'),
('ORD20240702002', 3, 'MyBatis底层原理', '图书教材', 59.00, 5, 295.00, '已完成', '2024-07-02 16:45:00'),
('ORD20240703001', 4, '纯棉亲肤毛巾', '生活居家', 29.90, 10, 299.00, '已完成', '2024-07-03 08:10:00'),
('ORD20240703002', 1, '高性能轻薄本', '数码电子', 5999.00, 1, 5999.00, '待发货', '2024-07-03 11:30:00'),
('ORD20240704001', 5, '无线降噪耳机', '数码电子', 499.00, 1, 499.00, '已取消', '2024-07-04 09:00:00'),
('ORD20240704002', 2, 'Spring Boot实战', '图书教材', 69.00, 2, 138.00, '已完成', '2024-07-04 13:25:00'),
('ORD20240704003', 1, '高性能轻薄本', '数码电子', 5999.00, 2, 11998.00, '已发货', '2024-07-04 15:50:00'),
('ORD20240705001', 3, 'MyBatis底层原理', '图书教材', 59.00, 1, 59.00, '待发货', '2024-07-05 08:00:00'),
('ORD20240705002', 4, '纯棉亲肤毛巾', '生活居家', 29.90, 5, 149.50, '已完成', '2024-07-05 10:30:00'),
('ORD20240705003', 5, '无线降噪耳机', '数码电子', 499.00, 3, 1497.00, '已完成', '2024-07-05 14:00:00');

INSERT INTO operation_log (username, operation, module, detail, ip, create_time) VALUES
('admin', '登录', '系统', '管理员登录系统', '127.0.0.1', '2024-07-05 08:00:00'),
('admin', '新增', '商品管理', '新增商品：高性能轻薄本', '127.0.0.1', '2024-07-05 08:10:00'),
('admin', '编辑', '商品管理', '编辑商品ID:1', '127.0.0.1', '2024-07-05 08:20:00'),
('admin', '新增', '分类管理', '新增分类：数码电子', '127.0.0.1', '2024-07-05 08:30:00'),
('admin', '删除', '商品管理', '删除商品ID:5', '127.0.0.1', '2024-07-05 09:00:00'),
('admin', '查看', '订单管理', '查看订单列表', '127.0.0.1', '2024-07-05 09:15:00'),
('admin', '新增', '商品管理', '新增商品：无线降噪耳机', '127.0.0.1', '2024-07-05 09:30:00'),
('admin', '编辑', '用户管理', '修改用户bob状态', '127.0.0.1', '2024-07-05 10:00:00'),
('admin', '导出', '报表统计', '导出商品统计报表', '127.0.0.1', '2024-07-05 10:30:00'),
('admin', '修改', '系统设置', '修改系统名称', '127.0.0.1', '2024-07-05 11:00:00');
