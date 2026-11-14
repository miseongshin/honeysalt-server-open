-- 태그 기본 데이터 (2026-11-14)
-- 1. 회원 태그 — 마이페이지 「나의 대표태그」에서 고를 수 있는 다섯 묶음의 태그 (honeysalt-vue 화면 보기와 같게)
--    관심사는 개인 상태를 드러내지 않는 태그만 둔다 (회원 정보에 건강 · 마음 상태를 저장하지 않는다)
-- 2. 글 태그 — 고민 글에 붙이는 #상황 태그 (tag_group 없음) · 회원 정보에 저장하지 않는다
-- 이름은 Tag.normalize() 를 거친 값으로 넣는다 — 기호 · 공백을 지우고 영문은 소문자 ("헬스-상" → 헬스상 · "일·진로" → 일진로 · "성격유형A" → 성격유형a)
-- 이름 앞에 묶음을 붙이지 않는다 — 글에 #가족 을 쓰면 관심사 「가족」에 붙는다 (uk_tag_name)
-- MBTI · 성격유형만 앞에 mbti · 성격유형 을 붙인다 — #T 같은 한 글자 태그나 #A형 같은 혈액형 태그와 이름이 겹치지 않게
-- 다국어 전까지 화면에는 이 이름이 그대로 보인다
-- 묶음 안 순서는 tag_id 순(findByTagGroupOrderByIdAsc) — 화면 보기 순서대로 넣는다

insert into tag (tag_group, lang, name, created_at, updated_at) values
-- 관심사 · 여러 개
('INTEREST', 'ko', '인간관계', now(), now()),
('INTEREST', 'ko', '연애', now(), now()),
('INTEREST', 'ko', '가족', now(), now()),
('INTEREST', 'ko', '일진로', now(), now()),
('INTEREST', 'ko', '돈관리', now(), now()),
('INTEREST', 'ko', '살림', now(), now()),
('INTEREST', 'ko', '공부', now(), now()),
('INTEREST', 'ko', '육아', now(), now()),
-- 신체 활동 · 종류마다 상 · 중 · 하 하나
('MOVEMENT', 'ko', '헬스상', now(), now()),
('MOVEMENT', 'ko', '헬스중', now(), now()),
('MOVEMENT', 'ko', '헬스하', now(), now()),
('MOVEMENT', 'ko', '러닝상', now(), now()),
('MOVEMENT', 'ko', '러닝중', now(), now()),
('MOVEMENT', 'ko', '러닝하', now(), now()),
('MOVEMENT', 'ko', '움직임상', now(), now()),
('MOVEMENT', 'ko', '움직임중', now(), now()),
('MOVEMENT', 'ko', '움직임하', now(), now()),
-- 생활리듬 · 하나
('RHYTHM', 'ko', '아침형', now(), now()),
('RHYTHM', 'ko', '중간형', now(), now()),
('RHYTHM', 'ko', '저녁형', now(), now()),
-- 성격유형 · 하나
('PERSONALITY_TYPE', 'ko', '성격유형a', now(), now()),
('PERSONALITY_TYPE', 'ko', '성격유형b', now(), now()),
('PERSONALITY_TYPE', 'ko', '성격유형c', now(), now()),
('PERSONALITY_TYPE', 'ko', '성격유형d', now(), now()),
-- MBTI · 뚜렷한 글자만, 축마다 하나
('MBTI', 'ko', 'mbtie', now(), now()),
('MBTI', 'ko', 'mbtii', now(), now()),
('MBTI', 'ko', 'mbtis', now(), now()),
('MBTI', 'ko', 'mbtin', now(), now()),
('MBTI', 'ko', 'mbtit', now(), now()),
('MBTI', 'ko', 'mbtif', now(), now()),
('MBTI', 'ko', 'mbtij', now(), now()),
('MBTI', 'ko', 'mbtip', now(), now());

-- 글 태그 · 나자신
insert into tag (tag_group, lang, name, created_at, updated_at) values
(null, 'ko', '완벽주의', now(), now()),
(null, 'ko', '미루기', now(), now()),
(null, 'ko', '걱정', now(), now()),
(null, 'ko', '불안', now(), now()),
(null, 'ko', '생각과다', now(), now()),
(null, 'ko', '자기비판', now(), now()),
(null, 'ko', '낮은자존감', now(), now()),
(null, 'ko', '실패두려움', now(), now()),
(null, 'ko', '자기혐오', now(), now()),
(null, 'ko', '비교', now(), now()),
(null, 'ko', '인정욕구', now(), now()),
(null, 'ko', '결정장애', now(), now()),
(null, 'ko', '시작어려움', now(), now()),
(null, 'ko', '집중어려움', now(), now()),
(null, 'ko', '감정억제', now(), now()),
(null, 'ko', '감정기복', now(), now()),
(null, 'ko', '분노조절', now(), now()),
(null, 'ko', '강박', now(), now()),
(null, 'ko', '충동성', now(), now()),
(null, 'ko', '번아웃', now(), now()),
(null, 'ko', '무기력', now(), now()),
(null, 'ko', '불면', now(), now()),
-- 글 태그 · 사람관계 (인간관계 · 연애 · 가족은 관심사와 같은 태그라 위에 있다)
(null, 'ko', '거절어려움', now(), now()),
(null, 'ko', '눈치보기', now(), now()),
(null, 'ko', '관계회피', now(), now()),
(null, 'ko', '갈등회피', now(), now()),
(null, 'ko', '과한책임감', now(), now()),
(null, 'ko', '혼자해결', now(), now()),
(null, 'ko', '의존성', now(), now()),
(null, 'ko', '외로움', now(), now());
