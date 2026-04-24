CREATE TABLE IF NOT EXISTS `doctor` (
  `id` VARCHAR(20) NOT NULL PRIMARY KEY,
  `username` VARCHAR(50) NOT NULL,
  `password` VARCHAR(100) NOT NULL,
  `name` VARCHAR(50) NOT NULL,
  `name_en` VARCHAR(50) NOT NULL,
  `title` VARCHAR(50) NOT NULL,
  `title_en` VARCHAR(50) NOT NULL,
  `department` VARCHAR(50) NOT NULL,
  `department_en` VARCHAR(50) NOT NULL,
  `avatar` VARCHAR(255) NOT NULL,
  `experience` VARCHAR(100) NOT NULL,
  `experience_en` VARCHAR(100) NOT NULL,
  `is_active` BOOLEAN NOT NULL DEFAULT FALSE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS `doctor_specialty` (
  `id` INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  `doctor_id` VARCHAR(20) NOT NULL,
  `specialty` VARCHAR(50) NOT NULL,
  `specialty_en` VARCHAR(50) NOT NULL,
  CONSTRAINT `fk_doctor_specialty` FOREIGN KEY (`doctor_id`) REFERENCES `doctor`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO `doctor` (`id`, `username`, `password`, `name`, `name_en`, `title`, `title_en`, `department`, `department_en`, `avatar`, `experience`, `experience_en`, `is_active`) VALUES
('doc001', 'dr-zhang-wei', '123456', '张伟医生', 'Dr. Zhang Wei', '主任医师', 'Chief Physician', '心内科', 'Cardiology', 'https://images.pexels.com/photos/5215024/pexels-photo-5215024.jpeg?auto=compress&cs=tinysrgb&w=400', '15年临床经验', '15 years of clinical experience', TRUE),
('doc002', 'dr-li-na', '123456', '李娜医生', 'Dr. Li Na', '副主任医师', 'Associate Chief Physician', '儿科', 'Pediatrics', 'https://images.pexels.com/photos/5327585/pexels-photo-5327585.jpeg?auto=compress&cs=tinysrgb&w=400', '10年临床经验', '10 years of clinical experience', TRUE),
('doc003', 'dr-wang-qiang', '123456', '王强医生', 'Dr. Wang Qiang', '主治医师', 'Attending Physician', '骨科', 'Orthopedics', 'https://images.pexels.com/photos/5452293/pexels-photo-5452293.jpeg?auto=compress&cs=tinysrgb&w=400', '8年临床经验', '8 years of clinical experience', TRUE),
('doc004', 'dr-liu-min', '123456', '刘敏医生', 'Dr. Liu Min', '主任医师', 'Chief Physician', '妇产科', 'Gynecology & Obstetrics', 'https://images.pexels.com/photos/5452201/pexels-photo-5452201.jpeg?auto=compress&cs=tinysrgb&w=400', '18年临床经验', '18 years of clinical experience', FALSE),
('doc005', 'dr-chen-jie', '123456', '陈杰医生', 'Dr. Chen Jie', '副主任医师', 'Associate Chief Physician', '消化内科', 'Gastroenterology', 'https://images.pexels.com/photos/5215024/pexels-photo-5215024.jpeg?auto=compress&cs=tinysrgb&w=400', '12年临床经验', '12 years of clinical experience', TRUE);

INSERT INTO `doctor_specialty` (`doctor_id`, `specialty`, `specialty_en`) VALUES
('doc001', '高血压', 'Hypertension'),
('doc001', '冠心病', 'Coronary Disease'),
('doc001', '心律失常', 'Arrhythmia'),
('doc002', '儿童感冒', 'Child Cold'),
('doc002', '儿童发育', 'Child Development'),
('doc002', '疫苗接种', 'Vaccination'),
('doc003', '骨折', 'Fracture'),
('doc003', '关节炎', 'Arthritis'),
('doc003', '运动损伤', 'Sports Injury'),
('doc004', '孕期保健', 'Prenatal Care'),
('doc004', '妇科炎症', 'Gynecological Infection'),
('doc004', '产后恢复', 'Postpartum Recovery'),
('doc005', '胃炎', 'Gastritis'),
('doc005', '肠道疾病', 'Intestinal Disease'),
('doc005', '肝病', 'Liver Disease');