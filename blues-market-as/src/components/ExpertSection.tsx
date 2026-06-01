import { useState } from 'react';
import { Award, Star, MessagesSquare, CheckCircle } from 'lucide-react';
import { Expert } from '../types';
import ExpertDetailModal from './ExpertDetailModal';

interface ExpertSectionProps {
  experts: Expert[];
  currentUserEmail: string;
}

export default function ExpertSection({ experts, currentUserEmail }: ExpertSectionProps) {
  const [selectedExpert, setSelectedExpert] = useState<Expert | null>(null);

  return (
    <section className="space-y-8 relative z-10 my-12" id="experts-section">
      <div className="flex justify-between items-end px-1">
        <div>
          <h2 className="text-2xl font-bold text-primary tracking-tight">이달의 전문가</h2>
          <p className="text-sm text-[#d5c4ab] mt-1">푸꾸옥 검증된 비즈니스 & 부동산 파트너</p>
        </div>
        <span className="text-[10px] text-[#dde3eb]/80 tracking-widest uppercase font-mono font-bold bg-white/5 px-3 py-1.5 rounded-lg border border-white/5">
          Verified Partners
        </span>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
        {experts.map((item) => (
          <div
            key={item.id}
            onClick={() => setSelectedExpert(item)}
            className="group relative expert-glass p-5 hover:border-primary/50 transition-all duration-500 cursor-pointer overflow-hidden rounded-[2rem] border border-white/5 hover:shadow-[0_10px_35px_rgba(255,186,32,0.1)]"
          >
            {/* Soft glowing ambient element inside gold outline card */}
            <div className="absolute inset-x-0 bottom-0 h-[2px] bg-gradient-to-r from-transparent via-primary/30 to-transparent opacity-0 group-hover:opacity-100 transition-opacity" />

            <div className="flex flex-col sm:flex-row items-start sm:items-center gap-5 relative z-10">
              {/* Profile image with verified pulse badge */}
              <div className="relative mx-auto sm:mx-0">
                <div className="w-22 h-22 rounded-2xl overflow-hidden ring-2 ring-white/10 shadow-2xl transition-transform duration-500 group-hover:scale-105">
                  <img
                    alt={item.name}
                    className="w-full h-full object-cover"
                    src={item.image}
                    referrerPolicy="no-referrer"
                  />
                </div>
                <div className="absolute -bottom-1.5 -right-1.5 bg-primary text-[#412d00] p-1.5 rounded-full shadow-lg border border-[#0e141a] pulse-badge">
                  <Award className="w-3.5 h-3.5 fill-current" />
                </div>
              </div>

              {/* Informative info */}
              <div className="flex-grow space-y-2 text-center sm:text-left w-full">
                <div className="flex flex-col sm:flex-row sm:items-center justify-between gap-1.5">
                  <h4 className="text-lg text-[#dde3eb] font-bold tracking-tight group-hover:text-primary transition-colors">
                    {item.name}
                  </h4>
                  <span className="inline-flex self-center sm:self-start gap-1 py-0.5 px-2 bg-primary/10 text-primary border border-primary/20 rounded-md text-[9px] font-bold tracking-widest uppercase font-mono">
                    Specialist
                  </span>
                </div>
                
                <p className="text-[11px] text-primary/80 font-bold uppercase tracking-wider font-mono">
                  {item.specialty}
                </p>

                {/* Stars and feedback */}
                <div className="flex items-center justify-center sm:justify-start gap-2.5 pt-2 border-t border-white/5">
                  <div className="flex items-center text-primary">
                    <Star className="w-4 h-4 fill-primary" />
                    <span className="text-xs font-bold text-[#dde3eb] ml-1">{item.rating.toFixed(1)}</span>
                  </div>
                  <span className="text-[10px] text-[#d5c4ab] font-mono">
                    ({item.reviewsCount}+ REVIEWS)
                  </span>
                  <div className="ml-auto text-primary/60 hover:text-primary text-[10px] font-bold flex items-center gap-1">
                    프로필 보기
                    <CheckCircle className="w-3 h-3" />
                  </div>
                </div>
              </div>
            </div>
          </div>
        ))}
      </div>

      {/* Expert detailed popup modal */}
      {selectedExpert && (
        <ExpertDetailModal
          expert={selectedExpert}
          onClose={() => setSelectedExpert(null)}
          currentUserEmail={currentUserEmail}
        />
      )}
    </section>
  );
}
