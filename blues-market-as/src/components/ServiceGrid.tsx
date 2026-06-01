import { Store, RefreshCw, Briefcase, Award, Car, Users } from 'lucide-react';
import { ServiceCategory } from '../types';

interface ServiceGridProps {
  onSelectCategory: (category: ServiceCategory) => void;
  activeCategory: string;
}

export default function ServiceGrid({ onSelectCategory, activeCategory }: ServiceGridProps) {
  const services = [
    {
      key: 'market' as ServiceCategory,
      label: '마켓',
      desc: 'Local Market',
      icon: Store,
      color: 'from-amber-400 to-yellow-600',
    },
    {
      key: 'flea_market' as ServiceCategory,
      label: '중고거래',
      desc: 'Used Trade',
      icon: RefreshCw,
      color: 'from-orange-400 to-red-500',
    },
    {
      key: 'jobs' as ServiceCategory,
      label: '구인구직',
      desc: 'Local Jobs',
      icon: Briefcase,
      color: 'from-blue-400 to-indigo-600',
    },
    {
      key: 'expert' as ServiceCategory,
      label: '전문가',
      desc: 'Verified Pros',
      icon: Award,
      color: 'from-yellow-400 to-amber-600',
    },
    {
      key: 'rental' as ServiceCategory,
      label: '렌탈',
      desc: 'Vehicle & Gear',
      icon: Car,
      color: 'from-emerald-400 to-teal-600',
    },
    {
      key: 'community' as ServiceCategory,
      label: '커뮤니티',
      desc: 'Local Forums',
      icon: Users,
      color: 'from-pink-400 to-purple-600',
    },
  ];

  return (
    <section className="grid grid-cols-3 md:grid-cols-6 gap-4 md:gap-8 relative z-10 my-8 md:my-14 px-1">
      {services.map((service) => {
        const Icon = service.icon;
        const isActive = activeCategory === service.key;
        return (
          <div
            key={service.key}
            className="service-btn-container"
          >
            <button
              onClick={() => onSelectCategory(service.key)}
              className="w-full flex flex-col items-center gap-3 md:gap-4 group cursor-pointer focus:outline-none"
            >
              <div
                className={`w-full aspect-square rounded-[1.8rem] md:rounded-[2rem] flex flex-col items-center justify-center service-glass relative overflow-hidden transition-all duration-300 ${
                  isActive
                    ? 'border-primary ring-2 ring-primary/35 shadow-[0_0_20px_rgba(255,186,32,0.3)] bg-primary/10'
                    : 'hover:border-primary/40 hover:scale-105 hover:bg-white/5 shadow-lg'
                }`}
              >
                {/* Embedded gradient glow for active service design */}
                <div className="absolute inset-0 bg-radial-gradient from-primary/10 via-transparent to-transparent opacity-0 group-hover:opacity-100 transition-opacity" />
                
                <Icon
                  className={`w-8 h-8 md:w-10 md:h-10 transition-all duration-300 ${
                    isActive 
                      ? 'text-primary scale-110 drop-shadow-[0_0_8px_rgba(255,186,32,0.6)]' 
                      : 'text-primary/80 group-hover:text-primary group-hover:scale-110'
                  }`}
                />
                
                <span className="hidden md:inline text-[9px] font-mono text-[#d5c4ab]/60 uppercase tracking-wider mt-1.5 opacity-0 group-hover:opacity-100 transition-opacity">
                  {service.desc}
                </span>
              </div>
              <span
                className={`text-xs md:text-sm font-bold tracking-tight transition-colors ${
                  isActive ? 'text-primary' : 'text-[#dde3eb]/80 group-hover:text-primary'
                }`}
              >
                {service.label}
              </span>
            </button>
          </div>
        );
      })}
    </section>
  );
}
