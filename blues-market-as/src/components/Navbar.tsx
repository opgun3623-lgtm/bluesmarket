import { useState } from 'react';
import { Menu, Globe, Bell, ChevronDown, Check, Sparkles } from 'lucide-react';
import { Language } from '../types';
import { showToast } from '../utils/toast';

interface NavbarProps {
  currentLang: Language;
  onLangChange: (lang: Language) => void;
  onTabChange: (category: string) => void;
  activeTab: string;
}

export default function Navbar({ currentLang, onLangChange, onTabChange, activeTab }: NavbarProps) {
  const [langOpen, setLangOpen] = useState(false);
  const [notifOpen, setNotifOpen] = useState(false);

  // Mock notifications list
  const notifications = [
    { id: 1, text: '🎉 새 멤버가 "이미나 전문가"의 컨설팅 리뷰를 작성했습니다.', time: '5분 전', read: false },
    { id: 2, text: '💬 "필름 카메라 세트" 판매자분이 대화를 요청하셨습니다.', time: '1시간 전', read: false },
    { id: 3, text: '🔥 실시간 인기 급상승: "푸꾸옥 북부 야시장 맛집" 리스트가 등록되었습니다.', time: '2시간 전', read: true }
  ];

  const languages = [
    { key: 'ko' as Language, label: '한국어', code: 'KR' },
    { key: 'en' as Language, label: 'English', code: 'EN' },
    { key: 'vi' as Language, label: 'Tiếng Việt', code: 'VI' }
  ];

  const getLanguageLabel = () => {
    const l = languages.find(lang => lang.key === currentLang);
    return l ? l.code : 'KR';
  };

  return (
    <nav className="fixed top-0 w-full z-50 flex justify-between items-center px-4 md:px-8 py-3.5 bg-[#0e141a]/60 backdrop-blur-3xl border-b border-white/5 shadow-2xl">
      {/* Brand logo & mobile menu trigger */}
      <div className="flex items-center gap-3">
        <button 
          onClick={() => onTabChange('all')}
          className="lg:hidden p-1.5 rounded-lg text-primary hover:bg-white/5 transition-colors"
          title="모든 카테고리"
        >
          <Menu className="w-6 h-6" />
        </button>
        <div 
          onClick={() => onTabChange('all')}
          className="flex items-center gap-2.5 cursor-pointer group active:scale-95 transition-transform"
        >
          <img
            alt="Blues Market Logo"
            className="h-8 md:h-10 w-auto object-contain transition-transform group-hover:scale-105"
            src="https://lh3.googleusercontent.com/aida-public/AB6AXuD6xpta1tn0bASUFzjTWbF7N0lCxc_JCKE-Cw9hOTQXCWYHNRbooysj6WDuFHDdhm1_OsDCZQgM_UH5xWaZ7r191ElKnDcdHuZBGYE8qzj0AcY3rMnDJEz4hkyUqhJ6y6UybP5ZeJCjDKfsLptITT6CYcwOfolzxWyEt-A1g6Sm7ReLS9_rIL74ymLmf_n7YcAbpl4nRS-2MASDBbFTCSI7X41PPt736uApbawnod-QLhOrvjQzWWYc20Ip74M-RjfgJmI-lL32FB4"
          />
          <div className="flex flex-col">
            <span className="font-display font-bold text-base md:text-xl text-primary tracking-tight leading-none">
              Blues Market
            </span>
            <span className="text-[9px] font-mono tracking-wider text-[#d5c4ab]/70 uppercase leading-none mt-1">
              Phu Quoc Premium
            </span>
          </div>
        </div>
      </div>

      {/* Desktop Navigation Links (Switches main section filters or lists) */}
      <div className="hidden lg:flex items-center gap-2">
        <button
          onClick={() => onTabChange('all')}
          className={`px-4 py-1.5 rounded-full text-sm font-semibold tracking-wide transition-all ${
            activeTab === 'all' 
              ? 'text-primary bg-primary/10 border border-primary/20 shadow-md' 
              : 'text-[#dde3eb]/70 hover:text-white hover:bg-white/5 border border-transparent'
          }`}
        >
          전체 홈
        </button>
        {[
          { key: 'market', value: '마켓' },
          { key: 'flea_market', value: '중고거래' },
          { key: 'jobs', value: '구인구직' },
          { key: 'expert', value: '전문가' },
          { key: 'rental', value: '렌탈' },
          { key: 'community', value: '커뮤니티 소식' }
        ].map((item) => (
          <button
            key={item.key}
            onClick={() => onTabChange(item.key)}
            className={`px-4 py-1.5 rounded-full text-sm font-semibold tracking-wide transition-all ${
              activeTab === item.key 
                ? 'text-primary bg-primary/10 border border-primary/20 shadow-md' 
                : 'text-[#dde3eb]/70 hover:text-white hover:bg-white/5 border border-transparent'
            }`}
          >
            {item.value}
          </button>
        ))}
      </div>

      {/* Right controls */}
      <div className="flex items-center gap-3">
        {/* Language switcher dropdown */}
        <div className="relative">
          <button
            onClick={() => {
              setLangOpen(!langOpen);
              setNotifOpen(false);
            }}
            className="flex items-center gap-1.5 bg-[#2f353c]/40 hover:bg-[#2f353c] px-3 py-1.5 rounded-full border border-white/10 transition-all cursor-pointer group"
          >
            <Globe className="w-4 h-4 text-primary group-hover:scale-110 transition-transform" />
            <span className="font-mono text-xs font-bold text-primary tracking-wider uppercase">
              {getLanguageLabel()}
            </span>
            <ChevronDown className={`w-3.5 h-3.5 text-[#dde3ec]/70 transition-transform duration-250 ${langOpen ? 'rotate-180' : ''}`} />
          </button>

          {/* Lang Dropdown Content */}
          {langOpen && (
            <div className="absolute right-0 mt-2.5 w-44 glass-card rounded-2xl overflow-hidden z-[60] py-1 border border-primary/20 bg-[#161c22]/90 shadow-2xl">
              {languages.map((item) => (
                <button
                  key={item.key}
                  onClick={() => {
                    onLangChange(item.key);
                    setLangOpen(false);
                  }}
                  className="w-full flex items-center justify-between px-4 py-3 hover:bg-primary/10 transition-colors group text-left"
                >
                  <div className="flex flex-col">
                    <span className={`text-sm font-medium ${currentLang === item.key ? 'text-primary' : 'text-[#dde3eb]'}`}>
                      {item.label}
                    </span>
                    <span className="text-[10px] text-[#d5c4ab] font-mono uppercase tracking-widest leading-none mt-0.5">
                      Phu Quoc {item.code}
                    </span>
                  </div>
                  {currentLang === item.key && (
                    <Check className="w-4 h-4 text-primary" />
                  )}
                </button>
              ))}
            </div>
          )}
        </div>

        {/* Notification system */}
        <div className="relative">
          <button
            onClick={() => {
              setNotifOpen(!notifOpen);
              setLangOpen(false);
            }}
            className="relative p-2 rounded-full border border-white/5 hover:bg-white/5 transition-all text-[#dde3eb]/80 hover:text-primary cursor-pointer active:scale-95"
          >
            <Bell className="w-5 h-5" />
            {notifications.some(n => !n.read) && (
              <span className="absolute top-1.5 right-1.5 w-2 h-2 rounded-full bg-red-500 ring-2 ring-[#0e141a]" />
            )}
          </button>

          {/* Notifications Dropdown Content */}
          {notifOpen && (
            <div className="absolute right-0 mt-3.5 w-80 md:w-96 glass-card rounded-2xl overflow-hidden z-[60] border border-primary/20 bg-[#161c22]/95 shadow-2xl p-4">
              <div className="flex items-center justify-between pb-3 border-b border-white/5 mb-2">
                <div className="flex items-center gap-1.5">
                  <Sparkles className="w-4 h-4 text-primary" />
                  <span className="text-sm font-bold text-primary">실시간 로컬 알림</span>
                </div>
                <span className="text-[10px] text-[#d5c4ab] uppercase font-mono tracking-wider">
                  Realtime News
                </span>
              </div>
              <div className="space-y-3 max-h-76 overflow-y-auto pr-1">
                {notifications.map((item) => (
                  <div
                    key={item.id}
                    className={`p-2.5 rounded-xl transition-all cursor-pointer border ${
                      item.read
                        ? 'bg-transparent border-transparent text-[#dde3eb]/60'
                        : 'bg-primary/5 hover:bg-primary/10 border-primary/10 text-[#dde3eb]'
                    }`}
                  >
                    <p className="text-xs font-medium leading-relaxed">{item.text}</p>
                    <span className="text-[9px] text-[#d5c4ab] font-mono mt-1 block">{item.time}</span>
                  </div>
                ))}
              </div>
            </div>
          )}
        </div>

        {/* User profile with visual gold glow */}
        <a 
          href="#profile" 
          onClick={(e) => { 
            e.preventDefault(); 
            showToast('E-mail: opgun3623@gmail.com\nLevel: Premium Local Resident', 'Blues Member PROFILE', 'success'); 
          }}
          className="w-8.5 h-8.5 md:w-9.5 md:h-9.5 rounded-full bg-[#2f353c] border border-primary/20 overflow-hidden ring-2 ring-primary/15 hover:ring-primary/45 transition-all duration-300 transform hover:scale-105 active:scale-95 flex-shrink-0"
        >
          <img
            alt="User Profile"
            className="w-full h-full object-cover"
            src="https://lh3.googleusercontent.com/aida-public/AB6AXuBo7oNo8R9FNpcwE2l-tvcemfxa8WhGzmOMfIvE9RVRgcU_98_HF3KTqx33SUlmqK6K9odHukE1UDADh5XeB4aUaLAF3JtnYIa_j7f81DApGmk9DV-Ku_GK7j7HqjQkAUrsq5fVPBAqQLeYdwp2cenrCZ9SuWTDbS5eCYPLeXRMsbI8_QeoT112rh9f1yJq5vjTQj9sBGx7ExZoC8jLTKNOIqgXphqkKbh2XaWQqwJwfgoaqwRyt01gsPqDSiFi2EEVtXgVH6dC9vU"
          />
        </a>
      </div>
    </nav>
  );
}
