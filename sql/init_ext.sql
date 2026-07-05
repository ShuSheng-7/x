-- =============================================
-- 智慧商品信息管理系统 - 新增表 SQL
-- 在原有 init.sql 基础上追加以下内容
-- =============================================

USE xiao;

-- 6. 创建操作日志表
DROP TABLE IF EXISTS operation_log;
CREATE TABLE operation_log (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL COMMENT '操作用户',
    operation VARCHAR(200) NOT NULL COMMENT '操作类型',
    module VARCHAR(100) COMMENT '操作模块',
    detail VARCHAR(500) COMMENT '操作详情',
    ip VARCHAR(50) COMMENT '操作IP',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '操作时间'
) ENGINE=InnoDB DEFAULT CHARSET utf8mb4 COMMENT='操作日志表';

-- 7. 创建订单表
DROP TABLE IF EXISTS `order`;
CREATE TABLE `order` (
    id INT AUTO_INCREMENT PRIMARY KEY,
    order_no VARCHAR(64) NOT NULL COMMENT '订单编号',
    product_id INT COMMENT '商品ID',
    product_name VARCHAR(100) COMMENT '商品名称',
    category VARCHAR(100) COMMENT '商品分类',
    price DOUBLE COMMENT '商品单价',
    quantity INT DEFAULT 1 COMMENT '购买数量',
    total_price DOUBLE COMMENT '订单总金额',
    status VARCHAR(20) DEFAULT '已完成' COMMENT '订单状态：已完成/已取消/待发货/已发货',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) ENGINE=InnoDB DEFAULT CHARSET utf8mb4 COMMENT='订单表';

-- =============================================
-- 插入测试数据
-- =============================================

-- 订单测试数据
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

-- 操作日志测试数据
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
