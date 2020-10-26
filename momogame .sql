-- phpMyAdmin SQL Dump
-- version 5.0.2
-- https://www.phpmyadmin.net/
--
-- Máy chủ: 127.0.0.1
-- Thời gian đã tạo: Th10 26, 2020 lúc 01:26 PM
-- Phiên bản máy phục vụ: 10.4.14-MariaDB
-- Phiên bản PHP: 7.3.22

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Cơ sở dữ liệu: `momogame`
--

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `tblanswer`
--

CREATE TABLE `tblanswer` (
  `id` varchar(255) NOT NULL,
  `content` varchar(255) NOT NULL,
  `is_true` tinyint(1) NOT NULL DEFAULT 0,
  `question_id` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Đang đổ dữ liệu cho bảng `tblanswer`
--

INSERT INTO `tblanswer` (`id`, `content`, `is_true`, `question_id`) VALUES
('04eeda9f-d0b6-47eb-868e-9c8756ddb086', 'Ngôi sao', 0, '1cf06f4a-caef-4af0-a660-8413b10aa02a'),
('06bc2bf3-2388-449c-9c25-286c39edf879', 'Bóng chày', 0, '8132654a-14b6-42fc-a985-92500c3c4615'),
('111a8859-84f4-40b1-bff1-273834df534d', 'Emma Stone', 1, '45ac6311-5b3b-4845-a27f-fafae44d01d1'),
('13f49659-c8de-4c8e-9a00-f732dda83b98', 'SK Group', 0, '10896e76-a97b-404c-b1ec-e6b40b1a107b'),
('163f2518-f78b-4f7b-88b4-9ee18f4247ee', 'Emma Roberts', 0, '45ac6311-5b3b-4845-a27f-fafae44d01d1'),
('18c2c6ad-b344-4d41-8196-71f42a1e5712', 'Charlie Puth', 0, 'b41ce9d2-7459-4078-82e3-f5403c12cd1d'),
('20b8c12d-7c80-43b4-85f5-832f7114d0f5', 'Nhiễm sắc thể số 1', 1, 'fc2a2632-8913-4e2d-9980-5105b52aa1a1'),
('24ecd18b-aa44-4374-a02f-cfcea849e5c6', 'Luis Figo', 0, 'd79079b1-bf3e-47b8-ba30-4aacbb6b0737'),
('2bff007c-eb60-489c-ac71-c178a77a74bd', 'Nhiễm sắc thể số 20', 0, 'fc2a2632-8913-4e2d-9980-5105b52aa1a1'),
('2ffbe95d-3f4c-4025-9dac-0d9c91e30b27', 'Westlife', 1, '4241c073-ef1d-4484-8ed3-369a4a4f7bd4'),
('3f1165ed-e495-4de8-85ac-404729a519e4', 'LG', 0, '10896e76-a97b-404c-b1ec-e6b40b1a107b'),
('54604159-720e-40bf-8a4e-133057f6a773', 'Bóng bầu dục', 0, '8132654a-14b6-42fc-a985-92500c3c4615'),
('5db5741d-bf1f-4106-8708-4bdbb3e1d939', '1973', 0, 'c25478bd-edea-4a19-ae03-009a47b7dc54'),
('63c44dfd-9741-4960-996a-4cd6ca9c2611', 'Bước sóng 510nm', 0, '1cf06f4a-caef-4af0-a660-8413b10aa02a'),
('731af354-46af-4a74-8a0a-0034689eef37', '1970', 0, 'c25478bd-edea-4a19-ae03-009a47b7dc54'),
('760d5f1c-fa97-4eae-b4e2-45f4293f1ddf', 'NSYNC', 0, '4241c073-ef1d-4484-8ed3-369a4a4f7bd4'),
('84e80a59-c14d-42ef-a059-b7bc7489500c', '1972', 1, 'c25478bd-edea-4a19-ae03-009a47b7dc54'),
('872e9c18-fbe6-4d09-a698-cfa63064e37e', 'Bóng đá', 0, '8132654a-14b6-42fc-a985-92500c3c4615'),
('8f54ed04-e3d0-479f-8e5d-63f51e34402d', 'Nhiễm sắc thể số 21', 0, 'fc2a2632-8913-4e2d-9980-5105b52aa1a1'),
('9433023a-973e-4861-9992-0a0d4398a6c5', 'Ag', 1, 'b7ae6dff-3181-4315-a196-5ccfecfc8fb3'),
('98243c33-942e-4668-837f-25c8dbd74eae', 'Bóng rổ', 1, '8132654a-14b6-42fc-a985-92500c3c4615'),
('9c5f3dc3-2da5-4c03-bac7-0590c4d77c18', 'Charli XCX', 0, 'b41ce9d2-7459-4078-82e3-f5403c12cd1d'),
('a4fbb357-ad1f-4ee7-8d29-339061ad02d4', 'Justin Bieber', 1, 'b41ce9d2-7459-4078-82e3-f5403c12cd1d'),
('a939ad0d-87e6-4acb-b675-0ed0f8cd1d02', 'Hyundai Heavy Industries', 0, '10896e76-a97b-404c-b1ec-e6b40b1a107b'),
('adff39bc-1a4c-42d2-94c7-66aa5eeaaf9b', 'Al', 0, 'b7ae6dff-3181-4315-a196-5ccfecfc8fb3'),
('b13d46d1-0b40-4844-964c-5daeb302cdd5', 'Roberto Carlos', 0, 'd79079b1-bf3e-47b8-ba30-4aacbb6b0737'),
('b3ce5cdf-7e4e-404a-8deb-9ff3049e8a3e', '2,6 triệu năm ánh sáng', 1, '1cf06f4a-caef-4af0-a660-8413b10aa02a'),
('b9823951-abec-4b4d-a2c1-5ecbcc48068e', 'Justin Timberlake', 0, 'b41ce9d2-7459-4078-82e3-f5403c12cd1d'),
('bb95b123-8e19-4509-915b-e4fd12651ddd', 'Hg', 0, 'b7ae6dff-3181-4315-a196-5ccfecfc8fb3'),
('bcf99ea5-b1fc-492c-9141-60d04aed810d', 'Samsung', 1, '10896e76-a97b-404c-b1ec-e6b40b1a107b'),
('c340bd3b-9e63-428a-be39-6cc9c0ef9e20', 'Zinedine Zidane', 0, 'd79079b1-bf3e-47b8-ba30-4aacbb6b0737'),
('c8e3484d-ba17-4d63-bc49-70ec8975953e', 'Backstreet Boys', 0, '4241c073-ef1d-4484-8ed3-369a4a4f7bd4'),
('cd4a3dd0-f5ee-4e86-b11a-db206b584dc7', 'Emma Waston', 0, '45ac6311-5b3b-4845-a27f-fafae44d01d1'),
('d97f18ae-3cbd-438b-94a2-3cca156280c4', 'Đường chân trời', 0, '1cf06f4a-caef-4af0-a660-8413b10aa02a'),
('de70f628-8aa8-43e6-aa49-65de78b3bfb3', 'David Beckham', 1, 'd79079b1-bf3e-47b8-ba30-4aacbb6b0737'),
('e0f44168-bcf1-4758-8939-06a0c7b4e596', '1969', 0, 'c25478bd-edea-4a19-ae03-009a47b7dc54'),
('ea34ade9-aa1e-42bf-a055-349d696646be', 'Au', 0, 'b7ae6dff-3181-4315-a196-5ccfecfc8fb3'),
('edc5b552-a264-44f7-957e-3ef328649838', 'Boyz II Men', 0, '4241c073-ef1d-4484-8ed3-369a4a4f7bd4'),
('f726f198-d5cd-4ea8-9ae1-d2ef79a2d4e6', 'Emma Thompson', 0, '45ac6311-5b3b-4845-a27f-fafae44d01d1'),
('fcc4afed-739d-4e98-9c31-12ad4d3a4a8c', 'Nhiêm sắc số 9', 0, 'fc2a2632-8913-4e2d-9980-5105b52aa1a1');

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `tbliqanswer`
--

CREATE TABLE `tbliqanswer` (
  `id` varchar(255) NOT NULL,
  `content` varchar(255) NOT NULL,
  `is_true` tinyint(1) NOT NULL DEFAULT 0,
  `iq_question_id` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `tbliqquestion`
--

CREATE TABLE `tbliqquestion` (
  `id` varchar(255) NOT NULL,
  `content` varchar(255) NOT NULL,
  `image` varchar(30) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `tblmatch`
--

CREATE TABLE `tblmatch` (
  `id` varchar(255) NOT NULL,
  `match_name` varchar(50) NOT NULL,
  `end_date` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `tblmatchresult`
--

CREATE TABLE `tblmatchresult` (
  `id` varchar(255) NOT NULL,
  `member_id` varchar(255) NOT NULL,
  `match_id` varchar(255) NOT NULL,
  `total_point` int(10) UNSIGNED NOT NULL,
  `result` varchar(30) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `tblmember`
--

CREATE TABLE `tblmember` (
  `id` varchar(255) NOT NULL,
  `username` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  `firstname` varchar(30) NOT NULL,
  `lastname` varchar(30) NOT NULL,
  `sex` varchar(10) NOT NULL,
  `birthday` varchar(255) NOT NULL,
  `iq_point` smallint(5) UNSIGNED NOT NULL DEFAULT 0,
  `accumulate_point` int(10) UNSIGNED NOT NULL DEFAULT 0,
  `is_active` tinyint(1) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Đang đổ dữ liệu cho bảng `tblmember`
--

INSERT INTO `tblmember` (`id`, `username`, `password`, `firstname`, `lastname`, `sex`, `birthday`, `iq_point`, `accumulate_point`, `is_active`) VALUES
('23ab15a2-ebac-4ca4-b572-d484b7b8c08d', 'nguyenhuuduc458@gmail.com', 'e10adc3949ba59abbe56e057f20f883e', 'Nguyễn', 'Hữu Đức', 'Nam', '21/10/2020', 0, 10, 1),
('3df8b939-abed-44d4-9db7-de6717a06be3', 'mvhix9@gmail.com', 'e10adc3949ba59abbe56e057f20f883e', 'Mạc Vĩ', 'Hào', 'Nam', '20/02/1999', 0, 0, 1),
('f35734cf-0b30-4208-8a4a-dc3490a51d33', 'pmhien2703@gmail.com', 'e10adc3949ba59abbe56e057f20f883e', 'Phạm', 'Minh Hiển', 'Nam', '23/10/2020', 0, 0, 1);

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `tblquestion`
--

CREATE TABLE `tblquestion` (
  `id` varchar(255) NOT NULL,
  `content` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Đang đổ dữ liệu cho bảng `tblquestion`
--

INSERT INTO `tblquestion` (`id`, `content`) VALUES
('c25478bd-edea-4a19-ae03-009a47b7dc54', '\"The Godfather\" được phát hành lần đầu tiên vào năm nào'),
('d79079b1-bf3e-47b8-ba30-4aacbb6b0737', 'Ai là \"Nhân vật thể thao của năm\" của BBC năm 2001'),
('4241c073-ef1d-4484-8ed3-369a4a4f7bd4', 'Bài hát \"My Love\" là một trong những bài hát nổi tiếng nhất của nhóm nam nào'),
('1cf06f4a-caef-4af0-a660-8413b10aa02a', 'Cái gì xa nhất bạn có thể nhìn thấy bằng mắt thường'),
('8132654a-14b6-42fc-a985-92500c3c4615', 'James Naismith đã phát minh ra trò chơi thể thao nào vào năm 1891'),
('b7ae6dff-3181-4315-a196-5ccfecfc8fb3', 'Ký hiệu hóa học cho bạc là gì'),
('b41ce9d2-7459-4078-82e3-f5403c12cd1d', 'Ngôi sao nhạc pop nào của Mỹ đã trở lại thành công trên bảng xếp hạng năm 2015 với đĩa đơn \"Sorry\" và \"Love Yourself\"'),
('45ac6311-5b3b-4845-a27f-fafae44d01d1', 'Nữ diễn viên chính đạt giải Oscar trong phim \"La La Land\" tên là gì'),
('fc2a2632-8913-4e2d-9980-5105b52aa1a1', 'Phân tử lớn nhất tạo thành một phần của cơ thể con người là gì'),
('10896e76-a97b-404c-b1ec-e6b40b1a107b', 'Tên của công ty công nghệ lớn nhất ở Hàn Quốc là gì');

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `tblrule`
--

CREATE TABLE `tblrule` (
  `id` varchar(255) NOT NULL,
  `content` varchar(50) NOT NULL,
  `value` int(11) UNSIGNED NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Đang đổ dữ liệu cho bảng `tblrule`
--

INSERT INTO `tblrule` (`id`, `content`, `value`) VALUES
('1d242de8-7177-4dd0-a349-db84ee158e21', 'QUESTION_NUMBER', 3),
('b08e02e7-e9d0-493e-93d1-2193031d0d1b', 'TIME_ANSWER', 5),
('c1dfbe52-ef49-4841-9e16-130567472be5', 'POINT_PLUS', 80);

--
-- Chỉ mục cho các bảng đã đổ
--

--
-- Chỉ mục cho bảng `tblanswer`
--
ALTER TABLE `tblanswer`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `content` (`content`),
  ADD KEY `fk_answer_question` (`question_id`);

--
-- Chỉ mục cho bảng `tbliqanswer`
--
ALTER TABLE `tbliqanswer`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `content` (`content`),
  ADD KEY `fk_iqanswer_iqquestion` (`iq_question_id`);

--
-- Chỉ mục cho bảng `tbliqquestion`
--
ALTER TABLE `tbliqquestion`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `image` (`image`);

--
-- Chỉ mục cho bảng `tblmatch`
--
ALTER TABLE `tblmatch`
  ADD PRIMARY KEY (`id`);

--
-- Chỉ mục cho bảng `tblmatchresult`
--
ALTER TABLE `tblmatchresult`
  ADD PRIMARY KEY (`id`),
  ADD KEY `fk_matchresult_member` (`member_id`),
  ADD KEY `fk_matchresult_match` (`match_id`);

--
-- Chỉ mục cho bảng `tblmember`
--
ALTER TABLE `tblmember`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `username` (`username`);

--
-- Chỉ mục cho bảng `tblquestion`
--
ALTER TABLE `tblquestion`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `content` (`content`);

--
-- Chỉ mục cho bảng `tblrule`
--
ALTER TABLE `tblrule`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `content` (`content`);

--
-- Các ràng buộc cho các bảng đã đổ
--

--
-- Các ràng buộc cho bảng `tblanswer`
--
ALTER TABLE `tblanswer`
  ADD CONSTRAINT `fk_answer_question` FOREIGN KEY (`question_id`) REFERENCES `tblquestion` (`id`);

--
-- Các ràng buộc cho bảng `tbliqanswer`
--
ALTER TABLE `tbliqanswer`
  ADD CONSTRAINT `fk_iqanswer_iqquestion` FOREIGN KEY (`iq_question_id`) REFERENCES `tbliqquestion` (`id`);

--
-- Các ràng buộc cho bảng `tblmatchresult`
--
ALTER TABLE `tblmatchresult`
  ADD CONSTRAINT `fk_matchresult_match` FOREIGN KEY (`match_id`) REFERENCES `tblmatch` (`id`),
  ADD CONSTRAINT `fk_matchresult_member` FOREIGN KEY (`member_id`) REFERENCES `tblmember` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
