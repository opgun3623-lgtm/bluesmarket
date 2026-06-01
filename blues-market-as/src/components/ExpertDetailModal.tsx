import React, { useState } from 'react';
import { X, Star, Calendar, Mail, Phone, MapPin, Send, CheckCircle2 } from 'lucide-react';
import { Expert } from '../types';

interface ExpertDetailModalProps {
  expert: Expert;
  onClose: () => void;
  currentUserEmail: string;
}

export default function ExpertDetailModal({ expert, onClose, currentUserEmail }: ExpertDetailModalProps) {
  const [requestSubmitted, setRequestSubmitted] = useState(false);
  const [inquiryText, setInquiryText] = useState('');
  const [preferredMethod, setPreferredMethod] = useState<'phone' | 'email'>('email');

  const handleSubmitInquiry = (e: React.FormEvent) => {
    e.preventDefault();
    if (!inquiryText.trim()) return;
    setRequestSubmitted(true);
    setInquiryText('');
  };

  return (
    <div className="fixed inset-0 z-50 flex items-center justify-center p-4 bg-[#0e141a]/92 backdrop-blur-md overflow-y-auto animate-fade-in">
      <div className="absolute inset-0 cursor-default" onClick={onClose} />

      <div className="relative w-full max-w-2xl glass-card bg-[#161c22]/98 border border-primary/20 shadow-[0_20px_50px_rgba(255,186,32,0.2)] overflow-hidden rounded-3xl z-10 p-6 md:p-8 space-y-6 max-h-[90vh] overflow-y-auto">
        
        {/* Close Button top-right */}
        <button
          onClick={onClose}
          className="absolute top-4 right-4 z-20 p-2 text-[#dde3eb]/70 hover:text-primary bg-black/40 hover:bg-black/60 rounded-full border border-white/5 transition-all cursor-pointer"
        >
          <X className="w-5 h-5" />
        </button>

        {/* Header Profile Info layout */}
        <div className="flex flex-col sm:flex-row items-center sm:items-start gap-6 pb-6 border-b border-white/5">
          <div className="relative flex-shrink-0">
            <div className="w-28 h-28 rounded-2xl overflow-hidden ring-4 ring-primary/20 shadow-2xl">
              <img
                alt={expert.name}
                className="w-full h-full object-cover"
                src={expert.image}
                referrerPolicy="no-referrer"
              />
            </div>
            <div className="absolute -bottom-2 -right-2 bg-primary text-[#412d00] p-1.5 rounded-full shadow-lg border border-[#161c22]">
              <Star className="w-4 h-4 fill-current text-[#412d00]" />
            </div>
          </div>

          <div className="text-center sm:text-left space-y-2">
            <div className="flex flex-col sm:flex-row sm:items-center gap-2">
              <h3 className="text-2xl font-bold text-white tracking-tight">{expert.name}</h3>
              <span className="inline-block py-0.5 px-2 bg-primary/25 text-primary border border-primary/30 rounded text-[9px] font-mono tracking-widest uppercase font-bold self-center md:self-start">
                VERIFIED PARTNER
              </span>
            </div>
            <p className="text-primary font-bold text-xs uppercase tracking-widest font-mono">
              {expert.specialty}
            </p>
            <div className="flex items-center justify-center sm:justify-start gap-2 text-xs text-[#d5c4ab] pt-1">
              <Star className="w-4 h-4 fill-primary text-primary" />
              <span className="font-bold text-[#dde3eb]">{expert.rating.toFixed(1)}</span>
              <span>•</span>
              <span>{expert.reviewsCount}+ 건의 만족스런 파트너 경험</span>
            </div>
          </div>
        </div>

        {/* Expert Bio and details */}
        <div className="space-y-4">
          <div className="space-y-1.5">
            <h4 className="text-xs font-bold uppercase tracking-widest text-primary/80">전문가 정보 및 약력</h4>
            <p className="text-sm text-[#dde3eb]/90 leading-relaxed font-normal">
              {expert.bio}
            </p>
          </div>

          {/* Core Services items list */}
          <div className="space-y-2.5 pt-2">
            <h4 className="text-xs font-bold uppercase tracking-widest text-primary/80">대표 컨설팅 제공 서비스</h4>
            <div className="grid gap-2">
              {expert.services.map((service, idx) => (
                <div key={idx} className="flex gap-2.5 p-3 rounded-xl bg-white/3 border border-white/5 items-start">
                  <CheckCircle2 className="w-4 h-4 text-primary mt-0.5 flex-shrink-0" />
                  <span className="text-xs text-[#dde3eb] leading-relaxed font-medium">{service}</span>
                </div>
              ))}
            </div>
          </div>
        </div>

        {/* Contact info card panel */}
        <div className="p-4 rounded-2xl bg-black/40 border border-white/5 grid gap-3 text-xs md:grid-cols-3">
          <div className="flex items-center gap-2">
            <Phone className="w-4 h-4 text-primary/70" />
            <div className="space-y-0.5">
              <span className="text-[9px] text-[#d5c4ab] uppercase block">직통 연락처</span>
              <span className="font-mono text-[#dde3eb]/90 font-semibold">{expert.phone}</span>
            </div>
          </div>
          <div className="flex items-center gap-2">
            <Mail className="w-4 h-4 text-primary/70" />
            <div className="space-y-0.5">
              <span className="text-[9px] text-[#d5c4ab] uppercase block">전자우편</span>
              <span className="font-mono text-[#dde3eb]/90 font-semibold">{expert.email}</span>
            </div>
          </div>
          <div className="flex items-center gap-2">
            <MapPin className="w-4 h-4 text-primary/70" />
            <div className="space-y-0.5">
              <span className="text-[9px] text-[#d5c4ab] uppercase block">사무소 위치</span>
              <span className="text-[#dde3eb]/90 font-semibold truncate">{expert.location}</span>
            </div>
          </div>
        </div>

        {/* Contact Inquiry Form */}
        <div className="p-5 rounded-2xl bg-gradient-to-br from-[#1a2026] to-[#0e141a] border border-primary/20 space-y-4">
          <div className="flex items-center justify-between">
            <span className="text-xs font-bold text-primary flex items-center gap-1.5 uppercase tracking-wider font-mono">
              <Calendar className="w-4 h-4" />
              Service Inquiry / 상담 예약
            </span>
            <span className="text-[8px] text-[#d5c4ab] font-mono">E-mail: {currentUserEmail}</span>
          </div>

          {requestSubmitted ? (
            <div className="p-4 bg-green-500/10 text-green-400 border border-green-500/25 rounded-xl space-y-2 text-center">
              <p className="text-sm font-bold">✓ 비즈니스 상담 예약 접수가 완수되었습니다!</p>
              <p className="text-xs text-[#d5c4ab] font-normal">
                전문가 님께서 확인하는 대로 즉시 이메일({currentUserEmail}) 혹은 전화연락을 드립니다. 잠시만 기다려 주십시오.
              </p>
              <button
                onClick={() => setRequestSubmitted(false)}
                className="mt-2 text-xs text-primary underline focus:outline-none"
              >
                다시 질문하기
              </button>
            </div>
          ) : (
            <form onSubmit={handleSubmitInquiry} className="space-y-3.5">
              <div className="space-y-2">
                <label className="text-[10px] text-[#d5c4ab] font-bold block uppercase tracking-widest">
                  컨설팅 상담하고 싶으신 용건 및 세부 현안을 적어주세요
                </label>
                <textarea
                  required
                  placeholder="예: 푸꾸옥 동남부 리조트 단지에 한식 F&B 가맹 법인을 신규 발급하려고 합니다. 타당성 점검 및 부동산 양도 계약 통역 견적을 문의합니다."
                  value={inquiryText}
                  onChange={(e) => setInquiryText(e.target.value)}
                  className="w-full h-24 bg-black/40 border border-white/5 rounded-xl p-3 text-xs text-white placeholder-white/30 focus:outline-none focus:ring-1 focus:ring-primary leading-relaxed"
                />
              </div>

              <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-3 pt-1">
                {/* Communication option */}
                <div className="flex items-center gap-3">
                  <span className="text-[10px] text-[#d5c4ab] font-mono">회신받으실 최적 채널:</span>
                  <div className="flex gap-2">
                    <button
                      type="button"
                      onClick={() => setPreferredMethod('email')}
                      className={`px-2.5 py-1 text-[10px] rounded font-bold transition-all ${
                        preferredMethod === 'email'
                          ? 'bg-primary text-[#412d00]'
                          : 'bg-white/5 text-[#dde3eb]/70 hover:bg-white/10'
                      }`}
                    >
                      이메일
                    </button>
                    <button
                      type="button"
                      onClick={() => setPreferredMethod('phone')}
                      className={`px-2.5 py-1 text-[10px] rounded font-bold transition-all ${
                        preferredMethod === 'phone'
                          ? 'bg-primary text-[#412d00]'
                          : 'bg-white/5 text-[#dde3eb]/70 hover:bg-white/10'
                      }`}
                    >
                      전화 연결
                    </button>
                  </div>
                </div>

                <button
                  type="submit"
                  className="px-5 py-2.5 bg-primary hover:bg-[#ff8a00] text-[#412d00] hover:text-white text-xs font-bold rounded-xl transition-all shadow-md flex items-center justify-center gap-1.5 cursor-pointer active:scale-95 self-end sm:self-auto"
                >
                  <Send className="w-3.5 h-3.5" />
                  비즈니스 연동 문의 접수
                </button>
              </div>
            </form>
          )}
        </div>

      </div>
    </div>
  );
}
