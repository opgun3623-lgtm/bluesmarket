import { Listing, Expert, CommunityPost } from './types';

export const INITIAL_LISTINGS: Listing[] = [
  {
    id: 'l-camera',
    title: '필름 카메라 세트',
    priceDisplay: '2,160,000 VND',
    priceValue: 2160000,
    category: 'flea_market',
    boardType: 'Flea Market',
    image: 'https://lh3.googleusercontent.com/aida-public/AB6AXuBF6trQOt3aOgJ90gVy8nqX7_pmjpDeoejq3nXso-vBBuGoJvEcPO0x66JmQE5eVsxoE7DcGCD6Z1_Ay2f6R0ClBHfso6F_B_xFvcfNTCfpY3wuUgiN1PPFeWupSrIew29vXKsxWnRvghpNmX5z5pdZMr2DCCfPN5os0GWU8K1z8vQJJALxUzlbHHI1goQBOg6SfkiQVaSNj2JgkzfjhZts5GYA6Q_ZBI0Eh3tPjHxsDKAgfW_8G-5HFPXnE-I_Ho32KmIq0O8hnaI',
    time: '2시간 전',
    location: '즈엉동',
    author: '조영동',
    description: '작동 점검이 완료된 수동 클래식 필름 카메라 세트입니다. 전용 플래시와 에이징 가죽 케이스, 그리고 흑백 필름 2롤을 함께 패키징했습니다. 빈티지 감성의 멋진 사진 결과물을 바로 촬영해 보실 수 있습니다. 보관 상태 특A급입니다.',
    views: 184,
    chatsCount: 5,
    bookmarksCount: 12,
    bookmarked: false,
    phone: '+84 921 555 444'
  },
  {
    id: 'l-designer',
    title: '프리랜서 디자이너 모집',
    priceDisplay: '협의 후 결정',
    priceValue: 0,
    category: 'jobs',
    boardType: 'Jobs',
    image: 'https://lh3.googleusercontent.com/aida-public/AB6AXuC9MD57IUeV4x0G33poGm-R289XVl3gkbXX9QqvYnt4EDiemHByEqgxxgIboNLXv3Z2ZGMoSDhWo1vqcVV-2XjGbvP9G773CiWx7bubBe5ucRJTchn5eZOcOK39yqUB0CMXH35XjHEdKivgCg2JY-ENGJSiuNXjnTpPb97HOclpA74XDsHaGGAcjI3Fvhg4AZXgic63MVe1SuDK7YisjdI_G5ZdHnCHt6H0Mu-rw1UQh7U_DTqMsOSMUpICOjf5O3GPVlWh4Z13beE',
    time: '어제',
    location: '소나시',
    author: '소나시 코워킹랩',
    description: '푸꾸옥 지역 신규 리조트 & 카페 F&B 브랜드 디자인을 진행해 주실 능력 있는 프리랜서 디자이너 분을 모십니다. 로고 브랜딩, 메뉴판, 간단한 브로셔 템플릿 작업이 주를 이룹니다. Figma 및 Adobe Illustrator 사용 필수이며, 일정과 보상 금액은 유연하게 조율이 가능하니 주저 없이 제안해 주세요.',
    views: 295,
    chatsCount: 14,
    bookmarksCount: 9,
    bookmarked: false,
    phone: '+84 921 777 888'
  },
  {
    id: 'l-apple',
    title: '프리미엄 슈가애플 5kg',
    priceDisplay: '450,000 VND',
    priceValue: 450000,
    category: 'market',
    boardType: 'Market',
    image: 'https://lh3.googleusercontent.com/aida-public/AB6AXuAbfT34GVGWzlNS2LWhH3nxYeBsOcXOkCGn7VVLK9iMoEn4F_fdIaCqeqH22QobS8WRVaMua3UzXPW4Y6OEHVMq47LkAapmwl76-0txWkrcu6M8RPdx_g9eVZGui58ZnXd8RfWiK14YD3SLKeAcx_JYvbksi6-vBI6jQghrfIU2zHVwnZE8EzJWZnmkz7_MVMwSz9EQ-d4tJRd4sCevjxCkJ4NzP1FwEgRlTg7uos21IifadYl18xBirjBjF8J1Kc2plePP0RMOdsY',
    time: '4시간 전',
    location: '로컬팜',
    author: '하이랜드 팜',
    description: '방금 직접 수확한 유기농 프리미엄 슈가애플(Na, 망망치)입니다. 푸꾸옥 동부 과수원에서 인공 비료 없이 친환경으로 재배해서 당도가 굉장히 높고 부드럽습니다. 수확된 박스는 5kg 규모로 포장되며, 중부 지역(즈엉동, 소나시)까지는 직접 안전하게 당일 무료 배송해 드립니다.',
    views: 122,
    chatsCount: 3,
    bookmarksCount: 8,
    bookmarked: false,
    phone: '+84 921 111 222'
  },
  {
    id: 'l-yoga',
    title: '미사용 요가 매트',
    priceDisplay: '320,000 VND',
    priceValue: 320000,
    category: 'flea_market',
    boardType: 'Flea Market',
    image: 'https://lh3.googleusercontent.com/aida-public/AB6AXuCiVrZR6qHg3hGbgMba9lEqx8GzF7oP5WibLXR2eNU4KJMhLCu1_5tRR0LJYT1ZNCjOvZzgvDLGTccng4YxkUi5bjzS0peNfwcgWQM-jgPq_HA0hVOPvjOG8iD7pDcM8_SgDnE1oenbMXO1B_VaB4WLFvqbH8JhiNhM0Yrsf-ae_dUPIWhvSEY5d9gAv9LLoLd9gb085FYlFcOhQcukfGPfI5ZTYy4Fd1sEpuBPDqRy9MM79WzaRAfceDWKgLxShE86kMR0G2QWmzs',
    time: '6시간 전',
    location: '안트이',
    author: '린지아',
    description: '지난 달 귀국길 선물용으로 여러 개 샀다가 남게 된 프리미엄 TPE 하이데피니션 넌슬립 요가 매트입니다. 사용하지 않은 완전한 신상품이며, 8mm 두께라 무릎이 아프지 않고 자세를 밀림 없이 잡기에 아주 탁월합니다. 보조 스트랩과 전용 메쉬 가방 함께 모두 챙겨 드립니다.',
    views: 94,
    chatsCount: 2,
    bookmarksCount: 4,
    bookmarked: false,
    phone: '+84 921 999 111'
  },
  {
    id: 'l-scooter',
    title: '혼다 비전 110 오토바이 렌탈 (최상 상태)',
    priceDisplay: '120,000 VND / 일',
    priceValue: 120000,
    category: 'rental',
    boardType: 'Rental',
    image: 'https://images.unsplash.com/photo-1558981806-ec527fa84c39?auto=format&fit=crop&q=80&w=400',
    time: '3시간 전',
    location: '즈엉동',
    author: '푸꾸옥 라이더',
    description: '2024년식 주행거리 5000km 미만의 연비 최강 오토바이 오토바이 혼다 비전 렌탈입니다. 즈엉동 시내 혹은 공항까지 무료 픽업/반납 지원합니다. 헬멧 2개 및 휴대폰 거치대 무상 증정해 드리며, 종합 자차 보험 포함되어 있으니 안전한 자유 여행을 만끽해 보세요.',
    views: 310,
    chatsCount: 15,
    bookmarksCount: 22,
    bookmarked: false,
    phone: '+84 921 444 333'
  },
  {
    id: 'l-yacht',
    title: '선셋 프라이빗 세일링 요트 투어',
    priceDisplay: '3,500,000 VND',
    priceValue: 3500000,
    category: 'rental',
    boardType: 'Rental',
    image: 'https://images.unsplash.com/photo-1567899378494-47b22a2ae96a?auto=format&fit=crop&q=80&w=400',
    time: '12시간 전',
    location: '소나시',
    author: '블루스 마리나 주식회사',
    description: '동남아 최고의 노을을 만끽할 수 있는 럭셔리 카타마란 크루즈 4시간 전세 스케줄입니다. 시원한 와인, 프리미엄 열대 과일 플래터, 웰컴 주스, 가벼운 바베큐 샌드위치가 코스로 대접됩니다. 소나시 마리나에서 매칭하여 출발해 단 한 번뿐인 고품격 로맨틱 모먼트를 만드세요.',
    views: 450,
    chatsCount: 28,
    bookmarksCount: 54,
    bookmarked: false,
    phone: '+84 908 123 321'
  },
  {
    id: 'l-villa',
    title: '해변 럭셔리 풀빌라 2박 회원권 특별양도',
    priceDisplay: '8,900,000 VND',
    priceValue: 8900000,
    category: 'market',
    boardType: 'Market',
    image: 'https://images.unsplash.com/photo-1540555700478-4be289fbecef?auto=format&fit=crop&q=80&w=400',
    time: '2일 전',
    location: '소나시',
    author: '제임스김',
    description: '푸꾸옥 리젠트 & 인터컨티넨탈 계열 최상위 독채 풀빌라 2박 숙박 회원권 급매합니다. 조식 4인 포함되어 있고, 프라이빗 인피니티 풀 및 버틀러 비서 서비스 혜택 무상 사용 가능합니다. 성수기 예약 우선권 부여된 고유 번호를 양도해 드리니 일정 맞으시는 분은 횡재 행운 놓치지 마세요.',
    views: 540,
    chatsCount: 19,
    bookmarksCount: 42,
    bookmarked: false,
    phone: '+84 905 555 999'
  }
];

export const INITIAL_EXPERTS: Expert[] = [
  {
    id: 'exp-mina',
    name: '이미나 전문가',
    specialty: '비즈니스 컨설팅 / 번역',
    agencySymbol: 'workspace_premium',
    image: 'https://lh3.googleusercontent.com/aida/ADBb0ug2MyALgk-LWFEILl4BKE4mPq-cLr0lXWutkY5LVjjYQaI-XECM7fbGqdktZXB8xwXqdefyCeoTM0UH4rYBC7l7WjSixJeRvQM5Re40uLFgz79Ns2XFbJkdm8p8_seqb3lIM8OkOhdysItW7PPKOQyr0OVl_LAQvyBFBH2bIIRqy33qshkCA3ychv-NQw0Yk1pI2CvNxr_hMiPtUV718dgA7gIaboH3jfwZOUR-G1q458xJsM6HyjhYfB4',
    rating: 4.9,
    reviewsCount: 120,
    bio: '푸꾸옥에서 6년째 거주하며 여러 리조트 및 외식 프랜차이즈, 현지 지사 설립 투자를 원스톱 자문 및 통번역해 온 국가 자격 소지 어학 전문가입니다. 한국 법인의 기업 등록부터 투자허가서(IRC), 기업등록증(ERC) 취득 및 관공서 소통까지 명확하고 완벽하게 지원해 드립니다.',
    services: [
      '신규 외투자본 비즈니스 라이센스 수속 에이전트',
      '전문 계약서 대조 감수 및 한-베 쌍방 통번역 자문',
      '푸꾸옥 정부 세무 감사 대비 회계/법무 전문 세션 조력'
    ],
    phone: '+84 901 234 567',
    email: 'mina.lee@blues.phuquoc',
    location: '베트남 푸꾸옥 즈엉동 타운 센터빌딩 4층'
  },
  {
    id: 'exp-jihoon',
    name: '박지훈 마스터',
    specialty: '현지 부동산 및 투어링',
    agencySymbol: 'workspace_premium',
    image: 'https://lh3.googleusercontent.com/aida/ADBb0uhbfq8wbNiUb-s-G2QZMafROhbEo918J2ddDFXbLtFA2PbgRpeihFt3e64lahrKRM8yRzn3_DTlhMhlXCpGQr2boqv8YJNd_9-Au_HSFKn4bxjZrpCvpQVH_4qCkkYqL_cI_7uEXxVJifpmkNLmY24xaZYPsX4WcM-JIqsD6HciFr3euo2F8Wzyot8oSnQqYASuY9c5PJfNm4EA5tHf8djHQY91C5PxKE0App65S2o4bM11i0d5UUxkLYs',
    rating: 5.0,
    reviewsCount: 85,
    bio: '푸꾸옥의 프리미엄 부동산 자산 종합 관리사입니다. 대형 카타마란 프라이빗 요트 투어 에이전트 및 소나시 한인 오너 연합회 이사를 역임 중입니다. 현지 등기 관계 분석, 합법적인 상권 실사 자문은 물론 명품 골프 레슨 스케줄 조력까지 럭셔리한 VIP 케어를 보증합니다.',
    services: [
      '푸꾸옥 최상위 상업용 풀빌라 및 호텔 신축 프로젝트 투자 자문',
      '법인 지점 전용 오피스 및 한인 요식업 임대 자산 컨설팅',
      '프라이빗 고품격 해상 요트 선셋 대여 및 스냅 촬영 서비스 조율'
    ],
    phone: '+84 908 987 654',
    email: 'jihoon.park@blues.phuquoc',
    location: '베트남 푸꾸옥 소나시 타운 하버로드 블록A'
  }
];

export const INITIAL_COMMUNITY: CommunityPost[] = [
  {
    id: 'p-nightmarket',
    title: '푸꾸옥 북부 야시장 맛집 리스트 공유합니다',
    content: '요즘 핫한 북부 그랜드월드 및 소나시 근처 야시장 가시는 자유 여행자분들을 위한 실거주자의 해산물 찐맛집 정리 가이드입니다.\n\n1. 꼬치구이 전문 "란콰이퐁" - 꼬치 하나당 10K~20K VND 수준으로 에어컨도 있고 가성비가 최고입니다.\n2. 생물 조개구이 및 머드크랩 전문 "냐항 호앙안" - 수족관 조개들을 바로 고르면 숯불이나 칠리로 조리해 줍니다. 칠리소스 타이거새우는 꼭 소독한 라임 소금 소스에 찍어 드시고, 남은 양념에 쌀국수 면 추가해서 싹싹 비벼 드세요! 눈탱이(덤터기) 우려 없는 청결 정찰제 식당입니다.',
    categoryName: 'Local Tips',
    commentsCount: 32,
    likes: 85,
    views: 430,
    date: '24',
    month: 'JAN',
    author: '푸꾸옥매니아',
    liked: false,
    comments: [
      { id: 'c1', author: '안트이요정', avatar: 'https://images.unsplash.com/photo-1534528741775-53994a69daeb?auto=format&fit=crop&q=80&w=100', content: '냐항 호앙안 지난주에 갔는데 치즈가리비 정말 맛있었습니다! 친절 설명 감사합니다.', time: '3시간 전' },
      { id: 'c2', author: '다나베롱', avatar: 'https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?auto=format&fit=crop&q=80&w=100', content: '란콰이퐁 맥주랑 먹기 딱 좋았어요. 유익한 로컬 꿀정보네요!', time: '1시간 전' }
    ]
  },
  {
    id: 'p-visa',
    title: '베트남 워킹비자 연장 팁 (2024년 기준)',
    content: '베트남 출입국 관리국 개정 규정에 맞추어 긴급 요약한 2024년도 최신 노동 상용 워킹비자(LD) 연장 및 임시 거주증(TRC) 발급 팁입니다.\n\n과거보다 법인 서류 입증 장벽이 상당히 타이트해졌습니다. 거주지 경찰서 선고 신고서(Tam Tru) 온라인 사본 출력이 필수이고, 소속 법인의 실물 날인이 기재된 노동 허가증 잔여 기간이 30일 이상 남았을 때 사전에 푸꾸옥 출입국 데스크에 신청하셔야 범칙금 추징이 안 됩니다.',
    categoryName: 'Guide',
    commentsCount: 45,
    likes: 110,
    views: 650,
    date: '22',
    month: 'JAN',
    author: '신비한베트남',
    liked: false,
    comments: [
      { id: 'c3', author: '푸꾸옥라떼', avatar: 'https://images.unsplash.com/photo-1494790108377-be9c29b29330?auto=format&fit=crop&q=80&w=100', content: '덕분에 벌금 낼 뻔한 일정 아슬아슬하게 살렸습니다. 땀주 증명서 정말 철저해졌네요.', time: '어제' }
    ]
  },
  {
    id: 'p-freemarket',
    title: '이번 주말 로컬 프리마켓 열려요!',
    content: '소나시 마리나 스퀘어 한인 상인 연합회가 후원하는 제3회 "오션 크리즈 비치사이드 플리 프리마켓" 오픈 소식입니다.\n\n이번 주 토요일 및 일요일 양일간 오후 4시부터 밤 10시까지 시원한 야자수 그늘 파티오 광장에서 개최됩니다. 푸꾸옥 천연 해수 소금, 프리미엄 유기농 망고 시럽, 핸드 크래프트 조개 램프 및 예쁜 빈티지 셔츠 등의 멋진 소품들이 즐비할 예정입니다. 비치 버스킹 공연과 푸드드링크 트럭존도 마련되어 주말 야간 힐링으로 가보시길 추천합니다.',
    categoryName: 'Events',
    commentsCount: 18,
    likes: 67,
    views: 312,
    date: '20',
    month: 'JAN',
    author: '블루스마켓',
    liked: false,
    comments: [
      { id: 'c4', author: '야자수네', avatar: 'https://images.unsplash.com/photo-1438761681033-6461ffad8d80?auto=format&fit=crop&q=80&w=100', content: '아이들이랑 푸드트럭 츄러스 먹으러 전야제부터 가려고요. 무조건 필참입니다!', time: '2일 전' }
    ]
  }
];
