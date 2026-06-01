import { Language } from '../types';

interface HeroProps {
  currentLang: Language;
}

export default function Hero({ currentLang }: HeroProps) {
  const translations = {
    ko: {
      eyebrow: 'Local Spotlight',
      title: (
        <>
          푸꾸옥의 노을이<br />
          당신의 일상이 되는 곳,<br />
          <span className="text-primary font-bold">블루스 마켓</span>
        </>
      ),
      sub: '단순한 거래를 넘어, 섬의 온기를 나누는 우리 동네 이야기를 만나보세요. 당신의 모든 순간이 더 빛날 수 있도록.',
    },
    en: {
      eyebrow: 'Local Spotlight',
      title: (
        <>
          Where Phu Quoc's Sunset<br />
          Becomes Your Daily Life,<br />
          <span className="text-primary font-bold">Blues Market</span>
        </>
      ),
      sub: 'Go beyond simple transactions and discover local island stories filled with warmth. Let every moment of yours shine brighter.',
    },
    vi: {
      eyebrow: 'Tiêu Điểm Địa Phương',
      title: (
        <>
          Nơi hoàng hôn Phú Quốc<br />
          Trở thành một phần cuộc sống,<br />
          <span className="text-primary font-bold">Blues Market</span>
        </>
      ),
      sub: 'Vượt qua các giao dịch thông thường, cùng sẻ chia sự ấm áp của hòn đảo tuyệt đẹp này. Để mỗi khoảnh khắc thêm rạng ngời.',
    },
  };

  const { eyebrow, title, sub } = translations[currentLang] || translations.ko;

  return (
    <section className="relative h-[480px] md:h-[620px] w-full overflow-hidden mb-8 md:mb-14 rounded-b-[2rem] border-b border-primary/10">
      <img
        alt="Phu Quoc Sunset Background"
        className="absolute inset-0 w-full h-full object-cover select-none object-bottom"
        src="https://lh3.googleusercontent.com/aida-public/AB6AXuAFlNT9ZdRlLp1fnjWaoadRwdKi0ly4y9VnWflp3K9BaAzqouR8OsAbyUXS5ydyT6CMIZxKcFPWLi1iFeSKX3vapSrI98jGN6zgzBGRzQIHNmufkgo28sAKlcFzre_vON89tMt5UDse0KZDo5hq0lu3oyk9Y4Woxqh86itVWiW8bN5SCuc-akuBaq004dBPQ89_Fs28EnM3ABoLBHOfUnBxfV5EmhHVLdJ0qSryJSzdPbXwlihMUZ6_yP9ia-iF3EYrs2tLu9Mqg80"
        referrerPolicy="no-referrer"
      />
      <div className="absolute inset-0 premium-gradient" />
      
      {/* Visual top subtle glow overlay */}
      <div className="absolute top-0 inset-x-0 h-40 bg-gradient-to-b from-[#0e141a]/90 to-transparent" />

      {/* Hero content aligned bottom left */}
      <div className="absolute bottom-12 md:bottom-20 left-0 w-full px-6 md:px-12 space-y-4 md:space-y-6 z-10">
        <div className="flex items-center gap-3">
          <span className="w-10 md:w-16 h-[1.5px] bg-primary animate-pulse" />
          <span className="font-mono text-xs text-primary font-bold tracking-[0.25em] uppercase">
            {eyebrow}
          </span>
        </div>
        <h1 className="text-3xl md:text-5xl lg:text-6xl text-white font-bold leading-[1.25] tracking-tight drop-shadow-lg">
          {title}
        </h1>
        <p className="text-sm md:text-lg text-white/85 max-w-xl leading-relaxed font-normal">
          {sub}
        </p>
      </div>
    </section>
  );
}
