CREATE DATABASE IF NOT EXISTS pet_adoption DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE pet_adoption;

-- 用户表
CREATE TABLE IF NOT EXISTS `user` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `username` VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    `password` VARCHAR(100) NOT NULL COMMENT '密码(BCrypt)',
    `nickname` VARCHAR(50) NOT NULL COMMENT '昵称',
    `phone` VARCHAR(20) DEFAULT NULL COMMENT '手机号',
    `email` VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
    `avatar` VARCHAR(255) DEFAULT NULL COMMENT '头像URL',
    `address` TEXT DEFAULT NULL COMMENT '地址',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表';

-- 宠物表
CREATE TABLE IF NOT EXISTS `pet` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `name` VARCHAR(50) NOT NULL COMMENT '宠物名',
    `breed` VARCHAR(50) NOT NULL COMMENT '品种',
    `age` INT NOT NULL COMMENT '年龄(月)',
    `gender` VARCHAR(10) NOT NULL COMMENT '性别: male/female',
    `size` VARCHAR(20) DEFAULT 'medium' COMMENT '体型: small/medium/large',
    `health_status` VARCHAR(255) NOT NULL COMMENT '健康状况',
    `personality` TEXT COMMENT '性格介绍',
    `description` TEXT COMMENT '详细描述',
    `image_url` VARCHAR(255) DEFAULT NULL COMMENT '图片URL',
    `status` VARCHAR(20) NOT NULL DEFAULT 'available' COMMENT '状态: available/pending/adopted',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='宠物表';

-- 领养申请表
CREATE TABLE IF NOT EXISTS `adoption_application` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `user_id` BIGINT NOT NULL COMMENT '申请人ID',
    `pet_id` BIGINT NOT NULL COMMENT '宠物ID',
    `reason` TEXT NOT NULL COMMENT '领养理由',
    `experience` TEXT COMMENT '养宠经验',
    `housing_type` VARCHAR(50) NOT NULL COMMENT '住房类型',
    `status` VARCHAR(20) NOT NULL DEFAULT 'pending' COMMENT '状态: pending/approved/rejected/cancelled',
    `reject_reason` TEXT COMMENT '拒绝原因',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`),
    FOREIGN KEY (`pet_id`) REFERENCES `pet`(`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='领养申请表';

-- =============================================
-- 初始化数据：测试用户
-- 密码统一为 123456 -> BCrypt hash
-- =============================================
INSERT INTO `user` (`username`, `password`, `nickname`, `phone`, `email`, `address`) VALUES
('testuser', '$2a$10$poX7RwIjyXiSmTGnsrQXZ.ZS2DvvZAidfJ.8ZR8TlDR8f3xzSPsgm', '张小明', '13800138000', 'zhangxm@example.com', '北京市朝阳区望京街道'),
('lihua', '$2a$10$poX7RwIjyXiSmTGnsrQXZ.ZS2DvvZAidfJ.8ZR8TlDR8f3xzSPsgm', '李华', '13912345678', 'lihua@example.com', '上海市浦东新区陆家嘴'),
('wangfang', '$2a$10$poX7RwIjyXiSmTGnsrQXZ.ZS2DvvZAidfJ.8ZR8TlDR8f3xzSPsgm', '王芳', '13666668888', 'wangfang@example.com', '广州市天河区珠江新城');


-- =============================================
-- 初始化数据：宠物（15只，涵盖猫、狗多品种）
-- 初始全部为 available，后续通过领养申请将部分改为 pending/adopted
-- 最终状态：12只 available、2只 pending（阿福、花花）、1只 adopted（大黄）
-- 注意：宠物列表接口仅返回 status='available' 的记录
-- =============================================
INSERT INTO `pet` (`name`, `breed`, `age`, `gender`, `size`, `health_status`, `personality`, `description`, `image_url`, `status`) VALUES
('小橘', '橘猫', 12, 'male', 'medium',
 '已绝育，已驱虫，疫苗齐全',
 '温顺亲人，喜欢被抚摸，偶尔会撒娇求零食',
 '小橘是一只非常可爱的橘猫，毛色金黄油亮，体型匀称。它性格温和，最喜欢趴在主人腿上打呼噜，非常适合家庭饲养。每天早上会准时叫你起床，是个贴心的小闹钟。',
 '/images/pets/cat-orange.jpg', 'available'),

('豆豆', '金毛寻回犬', 24, 'male', 'large',
 '已绝育，疫苗齐全，身体健康',
 '活泼好动，对人友善，喜欢户外运动和游泳',
 '豆豆是一只精力充沛的金毛犬，毛发浓密有光泽。它非常聪明，已经学会了坐下、握手、趴下等基本指令。特别喜欢和小朋友玩耍，是家庭的好伙伴。',
 '/images/pets/dog-golden.jpg', 'available'),

('咪咪', '英国短毛猫', 8, 'female', 'small',
 '已驱虫，疫苗齐全',
 '安静优雅，独立性强，喜欢安静的环境',
 '咪咪是一只蓝色英短，圆圆的脸蛋和铜色的大眼睛非常可爱。它性格安静，不会乱叫，喜欢在窗台上看风景，适合公寓饲养。偶尔会用头蹭你的手表示亲昵。',
 '/images/pets/cat-british.jpg', 'available'),

('旺财', '柴犬', 18, 'male', 'medium',
 '已绝育，已驱虫，疫苗齐全',
 '忠诚勇敢，警觉性高，喜欢散步和探索',
 '旺财是一只标准的赤色柴犬，表情丰富，非常上镜。它对主人非常忠诚，出门散步时会乖乖跟在身边。虽然偶尔有点倔强，但这正是柴犬的可爱之处。',
 '/images/pets/dog-shiba.jpg', 'available'),

('花花', '布偶猫', 6, 'female', 'medium',
 '疫苗齐全，身体健康',
 '温柔粘人，喜欢被抱，性格像小狗一样跟人走',
 '花花是一只海双色布偶猫，蓝色的眼睛如宝石般迷人。它性格温柔，被抱起来会像布偶一样放松，是理想的伴侣猫。喜欢跟着主人从房间到房间，片刻不离。',
 '/images/pets/cat-ragdoll.jpg', 'available'),

('大黄', '拉布拉多', 36, 'male', 'large',
 '已绝育，疫苗齐全，关节健康良好',
 '温和耐心，喜欢小孩，服从性好，适合导盲训练',
 '大黄是一只成年拉布拉多，性格非常温和稳重。它曾接受过基础服从训练，能听懂坐下、等待、过来等指令。特别喜欢和小朋友互动，是有小孩家庭的理想选择。',
 '/images/pets/dog-labrador.jpg', 'available'),

('小白', '萨摩耶', 10, 'female', 'large',
 '已驱虫，疫苗齐全',
 '活泼开朗，笑容治愈，喜欢玩耍和社交',
 '小白是一只纯白色的萨摩耶，被称为"微笑天使"。它非常喜欢和人互动，见到陌生人也会热情地摇尾巴。毛发蓬松柔软，需要定期梳理。适合有院子的家庭。',
 '/images/pets/dog-samoyed.jpg', 'available'),

('黑豆', '美国短毛猫', 15, 'male', 'small',
 '已绝育，已驱虫，疫苗齐全',
 '好奇心强，喜欢探索，偶尔调皮捣蛋',
 '黑豆是一只银虎斑美短，花纹清晰漂亮，体格健壮。它好奇心很强，喜欢探索家里的每个角落，偶尔会把桌上的东西推下去。虽然调皮但非常聪明，能学会开门。',
 '/images/pets/cat-american.jpg', 'available'),

('妞妞', '泰迪犬', 20, 'female', 'small',
 '疫苗齐全，身体健康',
 '聪明伶俐，喜欢撒娇，容易训练，不掉毛',
 '妞妞是一只棕色泰迪犬，毛发卷曲蓬松像个小玩偶。它非常聪明，学东西很快，已经会握手和转圈。不掉毛的特点让它非常适合对毛发过敏的家庭。',
 '/images/pets/dog-teddy.jpg', 'available'),

('阿福', '哈士奇', 14, 'male', 'large',
 '已绝育，疫苗齐全',
 '精力旺盛，表情丰富，需要大量运动和陪伴',
 '阿福是一只黑白色哈士奇，蓝色眼睛非常帅气。它精力充沛，每天需要至少一小时的运动。表情包制造机，经常做出让人捧腹的表情。适合喜欢运动的年轻主人。',
 '/images/pets/dog-husky.jpg', 'available'),

('小花', '三花猫', 9, 'female', 'small',
 '已驱虫，疫苗齐全',
 '独立自主，偶尔亲人，喜欢晒太阳和看鸟',
 '小花是一只漂亮的三花猫，花色独特，世界上找不到第二只一样的。它性格独立但偶尔也会主动跳到你腿上求抱抱。最喜欢在阳台上晒太阳，看窗外的小鸟。',
 '/images/pets/cat-calico.jpg', 'available'),

('球球', '柯基犬', 16, 'male', 'small',
 '已绝育，已驱虫，疫苗齐全',
 '活泼可爱，屁股圆圆，喜欢跑步和追球',
 '球球是一只三色柯基，小短腿和圆滚滚的屁股非常可爱。它性格开朗，走路摇摇摆摆非常治愈。喜欢追球和飞盘，虽然腿短但跑起来速度惊人。',
 '/images/pets/dog-corgi.jpg', 'available'),

('奶茶', '暹罗猫', 11, 'female', 'small',
 '已驱虫，疫苗齐全，身体健康',
 '话多爱叫，粘人程度堪比小狗，喜欢互动',
 '奶茶是一只重点色暹罗猫，深棕色的面罩和四肢配上奶白色的身体非常优雅。它是出了名的话痨猫，会用各种叫声和你"聊天"。非常粘人，适合能多陪伴的主人。',
 '/images/pets/cat-siamese.jpg', 'available'),

('毛毛', '比熊犬', 7, 'male', 'small',
 '疫苗齐全，身体健康，不掉毛',
 '性格开朗，喜欢表演，对人热情友好',
 '毛毛是一只纯白色比熊犬，圆圆的造型像一团棉花糖。它性格非常开朗，见到人就会兴奋地摇尾巴。不掉毛且体味小，非常适合室内饲养。喜欢学习新技能来讨主人欢心。',
 '/images/pets/dog-bichon.jpg', 'available'),

('虎斑', '狸花猫', 30, 'male', 'medium',
 '已绝育，已驱虫，疫苗齐全，体检一切正常',
 '独立坚强，捕鼠能手，忠诚护家',
 '虎斑是一只经典的中华狸花猫，身上的鱼骨纹清晰漂亮。它是天生的捕鼠能手，曾经在救助站帮忙抓过好几只老鼠。性格独立但对认定的主人非常忠诚，是看家护院的好帮手。',
 '/images/pets/cat-tabby.jpg', 'available');


-- =============================================
-- 初始化数据：领养申请样例（展示不同状态）
-- user_id=2 (李华) 提交了3个申请，user_id=3 (王芳) 提交了2个申请
-- =============================================

-- 李华申请领养大黄（已通过）
INSERT INTO `adoption_application` (`user_id`, `pet_id`, `reason`, `experience`, `housing_type`, `status`, `create_time`) VALUES
(2, 6, '我家有一个大院子，非常适合大型犬活动。家里有两个孩子，都非常喜欢狗狗，希望能给大黄一个温暖的家。', '之前养过一只金毛，有五年的大型犬饲养经验，熟悉日常护理和训练方法。', '独栋别墅', 'approved', '2025-12-01 10:30:00');

-- 大黄状态改为已领养
UPDATE `pet` SET `status` = 'adopted' WHERE `id` = 6;

-- 李华申请领养阿福（待审核）
INSERT INTO `adoption_application` (`user_id`, `pet_id`, `reason`, `experience`, `housing_type`, `status`, `create_time`) VALUES
(2, 10, '我每天都会去公园跑步，正好可以带哈士奇一起运动。家里空间很大，能满足哈士奇的活动需求。', '养过金毛和边牧，对大型犬的运动需求和性格特点非常了解。', '独栋别墅', 'pending', '2025-12-15 14:20:00');

-- 阿福状态改为待审核
UPDATE `pet` SET `status` = 'pending' WHERE `id` = 10;

-- 李华申请领养小橘（已拒绝）
INSERT INTO `adoption_application` (`user_id`, `pet_id`, `reason`, `experience`, `housing_type`, `status`, `reject_reason`, `create_time`) VALUES
(2, 1, '看到小橘的照片就被它的笑容治愈了，希望能领养回家。', '没有养猫经验，但看了很多养猫教程，做好了充分准备。', '高层公寓', 'rejected', '申请人目前已有一只待审核的大型犬申请，建议先完成当前领养再申请新宠物。', '2025-12-10 09:15:00');

-- 王芳申请领养花花（待审核）
INSERT INTO `adoption_application` (`user_id`, `pet_id`, `reason`, `experience`, `housing_type`, `status`, `create_time`) VALUES
(3, 5, '我是一名自由职业者，在家办公时间很多，可以给花花充足的陪伴。布偶猫一直是我的梦想猫咪。', '养过两只猫，一只英短一只美短，有丰富的养猫经验。家里已经准备好了猫爬架和各种用品。', '两室一厅公寓', 'pending', '2025-12-18 16:45:00');

-- 花花状态改为待审核
UPDATE `pet` SET `status` = 'pending' WHERE `id` = 5;

-- 王芳申请领养妞妞（已取消）
INSERT INTO `adoption_application` (`user_id`, `pet_id`, `reason`, `experience`, `housing_type`, `status`, `create_time`) VALUES
(3, 9, '妞妞太可爱了，不掉毛的特点很吸引我，因为我对毛发轻微过敏。', '之前养过一只比熊，有小型犬的饲养经验。', '两室一厅公寓', 'cancelled', '2025-12-05 11:00:00');
