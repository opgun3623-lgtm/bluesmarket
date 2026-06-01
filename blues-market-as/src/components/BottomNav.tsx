import { Home, Store, RefreshCw, Briefcase, Users } from 'lucide-react';
import { ServiceCategory } from '../types';

interface BottomNavProps {
  onTabChange: (tab: string) => void;
  activeTab: string;
}

export default function BottomNav({ onTabChange, activeTab }: BottomNavProps) {
  const tabs = [
    { key: 'all', label: '홈', icon: Home },
    { key: 'market', label: '마켓', icon: Store },
    { key: 'flea_market', label: '중고거래', icon: RefreshCw },
    { key: 'jobs', label: '구인구직', icon: Briefcase },
    { key: 'community', label: '커뮤니티', icon: Users },
  ];

  return (
    <nav className="fixed bottom-0 left-0 w-full z-40 flex justify-around items-center px-4 pb-8 pt-3 bg-[#0e141a]/90 backdrop-blur-3xl border-t border-white/5 shadow-[0_-8px_40px_rgba(0,0,0,0.6)] lg:hidden">
      {tabs.map((tab) => {
        const Icon = tab.icon;
        const isActive = activeTab === tab.key;
        return (
          <button
            key={tab.key}
            onClick={() => onTabChange(tab.key)}
            className={`flex flex-col items-center justify-center transition-all cursor-pointer relative py-1 focus:outline-none ${
              isActive ? 'text-primary' : 'text-[#d5c4ab]/60'
            }`}
          >
            <Icon className="w-5 h-5" />
            <span className="text-[10px] mt-1 font-bold">{tab.label}</span>
            {isActive && <span className="absolute bottom-[-10px] w-1.5 h-1.5 rounded-full bg-primary shadow-[0_0_8px_#ffba20]" />}
          </button>
        );
      })}
    </nav>
  );
}
