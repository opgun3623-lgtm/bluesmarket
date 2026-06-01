import React, { useState } from 'react';
import { X, Sparkles, Image as ImageIcon, CheckCircle, Plus } from 'lucide-react';
import { ServiceCategory } from '../types';
import { showToast } from '../utils/toast';

interface CreateModalProps {
  onClose: () => void;
  onSaveListing: (data: {
    title: string;
    description: string;
    priceDisplay: string;
    category: ServiceCategory;
    boardType: string;
    location: string;
    author: string;
    image: string;
  }) => void;
  onSavePost: (data: {
    title: string;
    content: string;
    categoryName: string;
    author: string;
  }) => void;
}

export default function CreateModal({ onClose, onSaveListing, onSavePost }: CreateModalProps) {
  const [mode, setMode] = useState<'listing' | 'post'>('listing');
  
  // Listing-specific state
  const [listingCategory, setListingCategory] = useState<ServiceCategory>('flea_market');
  const [price, setPrice] = useState('');
  const [priceType, setPriceType] = useState<'strict' | 'negotiable'>('strict');

  // Shared state
  const [title, setTitle] = useState('');
  const [description, setDescription] = useState('');
  const [location, setLocation] = useState('즈엉동');
  const [author, setAuthor] = useState('');

  // Preset images selection layout
  const PRESET_IMAGES = [
    { label: '클래식 카메라', url: 'https://lh3.googleusercontent.com/aida-public/AB6AXuBF6trQOt3aOgJ90gVy8nqX7_pmjpDeoejq3nXso-vBBuGoJvEcPO0x66JmQE5eVsxoE7DcGCD6Z1_Ay2f6R0ClBHfso6F_B_xFvcfNTCfpY3wuUgiN1PPFeWupSrIew29vXKsxWnRvghpNmX5z5pdZMr2DCCfPN5os0GWU8K1z8vQJJALxUzlbHHI1goQBOg6SfkiQVaSNj2JgkzfjhZts5GYA6Q_ZBI0Eh3tPjHxsDKAgfW_8G-5HFPXnE-I_Ho32KmIq0O8hnaI' },
    { label: '열대 푸드망', url: 'https://lh3.googleusercontent.com/aida-public/AB6AXuAbfT34GVGWzlNS2LWhH3nxYeBsOcXOkCGn7VVLK9iMoEn4F_fdIaCqeqH22QobS8WRVaMua3UzXPW4Y6OEHVMq47LkAapmwl76-0txWkrcu6M8RPdx_g9eVZGui58ZnXd8RfWiK14YD3SLKeAcx_JYvbksi6-vBI6jQghrfIU2zHVwnZE8EzJWZnmkz7_MVMwSz9EQ-d4tJRd4sCevjxCkJ4NzP1FwEgRlTg7uos21IifadYl18xBirjBjF8J1Kc2plePP0RMOdsY' },
    { label: '작업용 랩톱 노트북', url: 'https://lh3.googleusercontent.com/aida-public/AB6AXuC9MD57IUeV4x0G33poGm-R289XVl3gkbXX9QqvYnt4EDiemHByEqgxxgIboNLXv3Z2ZGMoSDhWo1vqcVV-2XjGbvP9G773CiWx7bubBe5ucRJTchn5eZOcOK39yqUB0CMXH35XjHEdKivgCg2JY-ENGJSiuNXjnTpPb97HOclpA74XDsHaGGAcjI3Fvhg4AZXgic63MVe1SuDK7YisjdI_G5ZdHnCHt6H0Mu-rw1UQh7U_DTqMsOSMUpICOjf5O3GPVlWh4Z13beE' },
    { label: '요가 휘트니스 세트', url: 'https://lh3.googleusercontent.com/aida-public/AB6AXuCiVrZR6qHg3hGbgMba9lEqx8GzF7oP5WibLXR2eNU4KJMhLCu1_5tRR0LJYT1ZNCjOvZzgvDLGTccng4YxkUi5bjzS0peNfwcgWQM-jgPq_HA0hVOPvjOG8iD7pDcM8_SgDnE1oenbMXO1B_VaB4WLFvqbH8JhiNhM0Yrsf-ae_dUPIWhvSEY5d9gAv9LLoLd9gb085FYlFcOhQcukfGPfI5ZTYy4Fd1sEpuBPDqRy9MM79WzaRAfceDWKgLxShE86kMR0G2QWmzs' },
    { label: '휴양지 카타마란 크루즈', url: 'https://images.unsplash.com/photo-1567899378494-47b22a2ae96a?auto=format&fit=crop&q=80&w=400' },
    { label: '안락한 풀빌라 전경', url: 'https://images.unsplash.com/photo-1540555700478-4be289fbecef?auto=format&fit=crop&q=80&w=400' },
    { label: '혼다 스쿠터 오토바이', url: 'https://images.unsplash.com/photo-1558981806-ec527fa84c39?auto=format&fit=crop&q=80&w=400' }
  ];

  const [selectedImgIdx, setSelectedImgIdx] = useState(0);

  // Community-specific state
  const [postCategory, setPostCategory] = useState('Local Tips');

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault();
    if (!title.trim() || !description.trim() || !author.trim()) {
      showToast('일부 필수 입력란이 누락되었습니다!', '입력 오류', 'warning');
      return;
    }

    if (mode === 'listing') {
      const priceDisplay = priceType === 'negotiable' ? '협의 후 결정' : `${Number(price).toLocaleString()} VND`;
      const boardTypes: Record<string, string> = {
        market: 'Market',
        flea_market: 'Flea Market',
        jobs: 'Jobs',
        rental: 'Rental'
      };

      onSaveListing({
        title,
        description,
        priceDisplay,
        category: listingCategory,
        boardType: boardTypes[listingCategory] || 'Market',
        location,
        author,
        image: PRESET_IMAGES[selectedImgIdx].url
      });
    } else {
      onSavePost({
        title,
        content: description,
        categoryName: postCategory,
        author
      });
    }

    onClose();
  };

  return (
    <div className="fixed inset-0 z-50 flex items-center justify-center p-4 bg-[#0e141a]/93 backdrop-blur-md overflow-y-auto animate-fade-in">
      <div className="absolute inset-0 cursor-default" onClick={onClose} />

      <div className="relative w-full max-w-xl glass-card bg-[#161c22]/98 border border-primary/20 shadow-[0_20px_50px_rgba(255,186,32,0.2)] overflow-hidden rounded-3xl z-10 p-5 md:p-7 space-y-5 max-h-[90vh] overflow-y-auto">
        
        {/* Close button */}
        <button
          onClick={onClose}
          className="absolute top-4 right-4 z-20 p-2 text-[#dde3eb]/70 hover:text-primary bg-black/40 hover:bg-black/60 rounded-full border border-white/5 transition-all cursor-pointer"
        >
          <X className="w-5 h-5" />
        </button>

        <div className="flex items-center gap-1.5 pb-2 border-b border-white/5">
          <Sparkles className="w-5 h-5 text-primary animate-pulse" />
          <h3 className="text-lg md:text-xl font-bold text-white tracking-tight">새 소식 / 거래 등록하기</h3>
        </div>

        {/* Global toggler between Listing or Community Post */}
        <div className="grid grid-cols-2 bg-black/40 p-1.5 rounded-2xl border border-white/5">
          <button
            type="button"
            onClick={() => setMode('listing')}
            className={`py-2 text-xs font-bold rounded-xl transition-all ${
              mode === 'listing'
                ? 'bg-primary text-[#412d00] shadow-md'
                : 'text-[#dde3eb]/70 hover:text-white'
            }`}
          >
            장터 거래 / 렌탈 등록
          </button>
          <button
            type="button"
            onClick={() => setMode('post')}
            className={`py-2 text-xs font-bold rounded-xl transition-all ${
              mode === 'post'
                ? 'bg-primary text-[#412d00] shadow-md'
                : 'text-[#dde3eb]/70 hover:text-white'
            }`}
          >
            동네 이야기 작성 (라운지)
          </button>
        </div>

        {/* Unified Form */}
        <form onSubmit={handleSubmit} className="space-y-4 text-xs">
          {/* Shared Writer display */}
          <div className="grid grid-cols-2 gap-4">
            <div className="space-y-1.5">
              <label className="text-[10px] text-[#d5c4ab] font-bold uppercase tracking-wider block">작성자 닉네임 *</label>
              <input
                type="text"
                required
                maxLength={12}
                placeholder="예: 푸꾸옥서거주중"
                value={author}
                onChange={(e) => setAuthor(e.target.value)}
                className="w-full bg-black/40 border border-white/5 rounded-xl p-3 text-white focus:outline-none focus:border-primary"
              />
            </div>

            <div className="space-y-1.5">
              <label className="text-[10px] text-[#d5c4ab] font-bold uppercase tracking-wider block">거래 / 활동 동네 *</label>
              <select
                value={location}
                onChange={(e) => setLocation(e.target.value)}
                className="w-full bg-[#161c22] border border-white/5 rounded-xl p-3 text-white focus:outline-none focus:border-primary cursor-pointer"
              >
                {['즈엉동', '소나시', '안트이', '로컬팜', '그랜드월드', '정동센터'].map(loc => (
                  <option key={loc} value={loc}>{loc}</option>
                ))}
              </select>
            </div>
          </div>

          {/* Mode-specific content */}
          {mode === 'listing' ? (
            <>
              {/* Board Selection */}
              <div className="space-y-1.5">
                <label className="text-[10px] text-[#d5c4ab] font-bold uppercase tracking-wider block">중분류 카테고리 *</label>
                <div className="flex gap-2">
                  {[
                    { key: 'flea_market', label: '중고매매' },
                    { key: 'market', label: '로컬마켓' },
                    { key: 'rental', label: '차량/기기 렌탈' },
                    { key: 'jobs', label: '구인구직' }
                  ].map(cat => (
                    <button
                      key={cat.key}
                      type="button"
                      onClick={() => setListingCategory(cat.key as ServiceCategory)}
                      className={`flex-1 py-2 rounded-xl font-bold border transition-all ${
                        listingCategory === cat.key
                          ? 'bg-primary/20 text-primary border-primary/45'
                          : 'bg-black/30 text-[#dde3eb]/70 border-white/5 hover:bg-black/50'
                      }`}
                    >
                      {cat.label}
                    </button>
                  ))}
                </div>
              </div>

              {/* Price Details */}
              <div className="space-y-1.5 bg-[#0e141a]/40 p-4 rounded-2xl border border-white/5">
                <div className="flex justify-between items-center mb-1.5">
                  <label className="text-[10px] text-[#d5c4ab] font-bold uppercase tracking-wider block">거래 금액 산정 *</label>
                  <div className="flex gap-2">
                    <button
                      type="button"
                      onClick={() => setPriceType('strict')}
                      className={`px-2 py-0.5 rounded font-bold ${priceType === 'strict' ? 'bg-primary/25 text-primary' : 'text-[#dde3eb]/50'}`}
                    >
                      정액 VND
                    </button>
                    <button
                      type="button"
                      onClick={() => setPriceType('negotiable')}
                      className={`px-2 py-0.5 rounded font-bold ${priceType === 'negotiable' ? 'bg-primary/25 text-primary' : 'text-[#dde3eb]/50'}`}
                    >
                      일정 조율 / 협의
                    </button>
                  </div>
                </div>

                {priceType === 'strict' && (
                  <div className="flex gap-2 items-center">
                    <input
                      type="number"
                      required
                      placeholder="예: 350000"
                      value={price}
                      onChange={(e) => setPrice(e.target.value)}
                      className="bg-black/40 border border-white/5 rounded-xl p-3 text-white focus:outline-none focus:border-primary flex-grow font-mono text-xs"
                    />
                    <span className="font-bold text-primary text-xs">VND</span>
                  </div>
                )}
              </div>

              {/* Interactive Image Presets Selector */}
              <div className="space-y-1.5">
                <label className="text-[10px] text-[#d5c4ab] font-bold uppercase tracking-wider flex items-center gap-1">
                  <ImageIcon className="w-3.5 h-3.5" />
                  프리미엄 썸네일 이미지 선택 *
                </label>
                <div className="flex gap-2 overflow-x-auto pb-1 pr-1 scrollbar-thin">
                  {PRESET_IMAGES.map((img, idx) => (
                    <button
                      key={idx}
                      type="button"
                      onClick={() => setSelectedImgIdx(idx)}
                      className={`flex-shrink-0 w-16 h-16 rounded-xl overflow-hidden relative border-2 ${
                        selectedImgIdx === idx ? 'border-primary shadow-lg scale-95' : 'border-transparent opacity-60 hover:opacity-100'
                      }`}
                      title={img.label}
                    >
                      <img src={img.url} className="w-full h-full object-cover" />
                      {selectedImgIdx === idx && (
                        <div className="absolute inset-0 bg-primary/20 flex items-center justify-center">
                          <CheckCircle className="w-4 h-4 text-primary fill-[#412d00]" />
                        </div>
                      )}
                    </button>
                  ))}
                </div>
              </div>
            </>
          ) : (
            /* Community Post Toggles */
            <div className="space-y-1.5">
              <label className="text-[10px] text-[#d5c4ab] font-bold uppercase tracking-wider block">게시판 카테고리 *</label>
              <div className="flex gap-2">
                {['Local Tips', 'Guide', 'Events'].map(cat => (
                  <button
                    key={cat}
                    type="button"
                    onClick={() => setPostCategory(cat)}
                    className={`flex-1 py-2 rounded-xl font-bold border transition-all ${
                      postCategory === cat
                        ? 'bg-primary/20 text-primary border-primary/45'
                        : 'bg-black/30 text-[#dde3eb]/70 border-white/5 hover:bg-black/50'
                    }`}
                  >
                    {cat === 'Local Tips' ? '💡 정보 팁' : cat === 'Guide' ? '✈ 가이드' : '🎉 축제/이벤트'}
                  </button>
                ))}
              </div>
            </div>
          )}

          {/* Title input */}
          <div className="space-y-1.5">
            <label className="text-[10px] text-[#d5c4ab] font-bold uppercase tracking-wider block">글 제목 *</label>
            <input
              type="text"
              required
              maxLength={40}
              placeholder={mode === 'listing' ? "예: 상태 완전 짱 클래식 요가 매터" : "예: 푸꾸옥 남부 선셋 명소 스냅 추천"}
              value={title}
              onChange={(e) => setTitle(e.target.value)}
              className="w-full bg-black/40 border border-white/5 rounded-xl p-3 text-white focus:outline-none focus:border-primary text-xs"
            />
          </div>

          {/* Description field */}
          <div className="space-y-1.5">
            <label className="text-[10px] text-[#d5c4ab] font-bold uppercase tracking-wider block">상세 세부 내역 기술 *</label>
            <textarea
              required
              placeholder={mode === 'listing' ? "양도하시는 물건의 상태나 구성품 보유 현황, 직거래 가능 여부를 소상히 알려주세요." : "푸꾸옥을 찾는 이들에게 가슴 훈훈하고 따뜻한 유익 정보를 올려 나누어 보세요."}
              value={description}
              onChange={(e) => setDescription(e.target.value)}
              className="w-full h-24 bg-black/40 border border-white/5 rounded-xl p-3 text-white placeholder-white/20 focus:outline-none focus:ring-1 focus:ring-primary leading-relaxed text-xs"
            />
          </div>

          {/* Submit btn */}
          <button
            type="submit"
            className="w-full py-3.5 bg-gradient-to-r from-primary to-gold text-[#412d00] font-black tracking-widest uppercase rounded-xl shadow-[0_10px_30px_rgba(255,186,32,0.4)] hover:shadow-primary/50 transition-all flex items-center justify-center gap-1.5 text-xs cursor-pointer active:scale-95 duration-200"
          >
            <Plus className="w-4 h-4 text-[#412d00]" />
            등록 완수 및 실시간 발행
          </button>
        </form>

      </div>
    </div>
  );
}
