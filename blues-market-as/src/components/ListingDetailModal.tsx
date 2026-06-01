import React, { useState } from 'react';
import { X, Heart, Eye, MessageSquare, Phone, MapPin, Send, MessageCircle } from 'lucide-react';
import { Listing } from '../types';

interface ListingDetailModalProps {
  listing: Listing;
  onClose: () => void;
  onToggleBookmark: () => void;
  currentUserEmail: string;
}

export default function ListingDetailModal({ listing, onClose, onToggleBookmark, currentUserEmail }: ListingDetailModalProps) {
  const [proposalPrice, setProposalPrice] = useState('');
  const [proposalSent, setProposalSent] = useState(false);
  const [chatFeed, setChatFeed] = useState<Array<{ sender: string; text: string; time: string }>>([
    { sender: listing.author, text: '안녕하세요! 본 물품에 대해 궁금하신 점이 있으시면 편하게 말씀해 주세요.', time: '방금 전' }
  ]);
  const [messageText, setMessageText] = useState('');
  const [activeTab, setActiveTab] = useState<'info' | 'chat'>('info');

  const handleSendProposal = (e: React.FormEvent) => {
    e.preventDefault();
    if (!proposalPrice.trim()) return;
    setProposalSent(true);
    setChatFeed(prev => [
      ...prev,
      { sender: '나 (구매희망자)', text: `📢 가격 제안을 보냈습니다: [${proposalPrice} VND]`, time: '방금 전' },
      { sender: listing.author, text: '가격 제안을 확인했습니다! 가치와 신선도/상태를 감안하여 긍정적으로 소통 후 결정하겠습니다. 감사합니다 😊', time: '방금 전' }
    ]);
    setProposalPrice('');
  };

  const handleSendMessage = (e: React.FormEvent) => {
    e.preventDefault();
    if (!messageText.trim()) return;
    const userMsg = messageText;
    setChatFeed(prev => [...prev, { sender: '나 (구매희망자)', text: userMsg, time: '방금 전' }]);
    setMessageText('');

    // Simulated merchant response
    setTimeout(() => {
      setChatFeed(prev => [
        ...prev,
        {
          sender: listing.author,
          text: `메시지 주셔서 대단히 고맙습니다! 현재 확인 후 곧 구체적으로 답변 또는 등록된 연락처(${listing.phone || '상세문의'})를 통해 상세 조율 안내 도와드리겠습니다!`,
          time: '방금 전'
        }
      ]);
    }, 1200);
  };

  return (
    <div className="fixed inset-0 z-50 flex items-center justify-center p-4 bg-[#0e141a]/90 backdrop-blur-md overflow-y-auto animate-fade-in">
      {/* Outer Click Close handler back */}
      <div className="absolute inset-0 cursor-default" onClick={onClose} />

      <div className="relative w-full max-w-3xl glass-card bg-[#161c22]/98 border border-primary/20 shadow-[0_15px_50px_rgba(255,186,32,0.15)] overflow-hidden rounded-3xl z-10 flex flex-col max-h-[90vh]">
        
        {/* Close Button top-right */}
        <button
          onClick={onClose}
          className="absolute top-4 right-4 z-20 p-2 text-[#dde3eb]/70 hover:text-primary bg-black/40 hover:bg-black/60 rounded-full border border-white/5 transition-all cursor-pointer"
        >
          <X className="w-5 h-5" />
        </button>

        {/* Banner image or tab toggler */}
        <div className="relative h-48 md:h-72 flex-shrink-0 bg-[#0e141a] overflow-hidden">
          <img
            alt={listing.title}
            className="w-full h-full object-cover select-none"
            src={listing.image}
            referrerPolicy="no-referrer"
          />
          <div className="absolute inset-0 bg-gradient-to-t from-[#161c22] via-[#161c22]/30 to-black/40" />
          
          <div className="absolute bottom-4 left-4 z-10 space-y-1">
            <span className="px-2.5 py-1 bg-primary/20 text-primary border border-primary/30 rounded text-[9px] font-bold uppercase tracking-wider font-mono">
              {listing.boardType}
            </span>
            <h3 className="text-xl md:text-3xl font-bold text-white drop-shadow-md">
              {listing.title}
            </h3>
          </div>
        </div>

        {/* Tab Selection */}
        <div className="flex border-b border-white/5 bg-[#0e141a]/40 p-1">
          <button
            onClick={() => setActiveTab('info')}
            className={`flex-1 py-3 text-sm font-semibold tracking-wide transition-all ${
              activeTab === 'info' 
                ? 'text-primary border-b-2 border-primary bg-primary/5' 
                : 'text-[#dde3eb]/70 hover:text-white'
            }`}
          >
            상세 정보
          </button>
          <button
            onClick={() => setActiveTab('chat')}
            className={`flex-1 py-3 text-sm font-semibold tracking-wide transition-all flex items-center justify-center gap-1.5 ${
              activeTab === 'chat' 
                ? 'text-primary border-b-2 border-primary bg-primary/5' 
                : 'text-[#dde3eb]/70 hover:text-white'
            }`}
          >
            <MessageSquare className="w-4 h-4" />
            1:1 판매자 톡톡 ({chatFeed.length > 1 ? chatFeed.length : ''})
          </button>
        </div>

        {/* Scrollable Content wrapper */}
        <div className="overflow-y-auto flex-grow p-5 md:p-6 space-y-6">
          {activeTab === 'info' ? (
            <>
              {/* Core numbers */}
              <div className="grid grid-cols-2 md:grid-cols-4 gap-4 pb-4 border-b border-white/5">
                <div className="bg-[#2f353c]/30 p-3 rounded-2xl border border-white/5 space-y-0.5">
                  <span className="text-[10px] text-[#d5c4ab] font-bold uppercase tracking-wider block">판매 가격</span>
                  <span className="text-base md:text-lg font-black text-primary font-mono">{listing.priceDisplay}</span>
                </div>
                <div className="bg-[#2f353c]/30 p-3 rounded-2xl border border-white/5 space-y-0.5">
                  <span className="text-[10px] text-[#d5c4ab] font-bold uppercase tracking-wider block">지역 정보</span>
                  <span className="text-sm font-bold text-[#dde3eb] flex items-center gap-1">
                    <MapPin className="w-3.5 h-3.5 text-primary" />
                    {listing.location} (Phu Quoc)
                  </span>
                </div>
                <div className="bg-[#2f353c]/30 p-3 rounded-2xl border border-white/5 space-y-0.5">
                  <span className="text-[10px] text-[#d5c4ab] font-bold uppercase tracking-wider block">등록 시간</span>
                  <span className="text-sm font-medium text-[#dde3eb]">{listing.time}</span>
                </div>
                <div className="bg-[#2f353c]/30 p-3 rounded-2xl border border-white/5 space-y-0.5">
                  <span className="text-[10px] text-[#d5c4ab] font-bold uppercase tracking-wider block">동네 판매원</span>
                  <span className="text-sm font-bold text-[#dde3eb]">{listing.author} 님</span>
                </div>
              </div>

              {/* Description section */}
              <div className="space-y-2.5">
                <h5 className="text-xs font-bold uppercase tracking-widest text-primary/80">내용 및 거래 세부 정보</h5>
                <p className="text-sm md:text-base text-[#dde3eb]/90 leading-relaxed whitespace-pre-wrap font-normal">
                  {listing.description}
                </p>
              </div>

              {/* Action panels: Call, Proposal or Favorites */}
              <div className="grid md:grid-cols-2 gap-4 pt-4 border-t border-white/5">
                {/* Contact phone card */}
                <div className="bg-[#1a2026] p-4.5 rounded-2xl border border-primary/10 flex items-center justify-between">
                  <div className="space-y-1">
                    <span className="text-[10px] text-primary font-bold uppercase tracking-widest block font-mono">
                      Fast Call Contact
                    </span>
                    <span className="text-medium font-bold text-white font-mono block">
                      {listing.phone || '+84 921 000 000'}
                    </span>
                  </div>
                  <a
                    href={`tel:${listing.phone}`}
                    className="p-3 bg-primary hover:bg-[#ff8a00] text-[#412d00] hover:text-white rounded-xl shadow-lg transition-all active:scale-95"
                    title="전화 걸기"
                  >
                    <Phone className="w-5 h-5" />
                  </a>
                </div>

                {/* Offer Price Proposal form */}
                <div className="bg-[#1a2026] p-4.5 rounded-2xl border border-primary/10">
                  <span className="text-[10px] text-primary font-bold uppercase tracking-widest block font-mono mb-2">
                    {proposalSent ? '제안 완료' : '네고 / 오퍼 가격제안'}
                  </span>
                  {proposalSent ? (
                    <div className="text-xs text-green-400 font-bold py-1.5 px-2 bg-green-500/10 rounded-lg">
                      ✓ 가격 제안이 판매자분 대화실에 접수되었습니다!
                    </div>
                  ) : (
                    <form onSubmit={handleSendProposal} className="flex gap-2">
                      <input
                        type="text"
                        placeholder="제안가 (VND)"
                        value={proposalPrice}
                        onChange={(e) => setProposalPrice(e.target.value)}
                        className="bg-black/40 border border-white/10 rounded-xl px-3 py-1.5 text-xs text-white focus:outline-none focus:border-primary flex-grow font-mono"
                      />
                      <button
                        type="submit"
                        className="px-3 py-1.5 bg-primary/20 hover:bg-primary/30 hover:text-primary text-primary/80 text-xs font-bold rounded-xl transition-all border border-primary/20"
                      >
                        제안
                      </button>
                    </form>
                  )}
                </div>
              </div>
            </>
          ) : (
            /* Seller 1:1 Live Interactive Chat */
            <div className="flex flex-col h-80 bg-[#0e141a]/60 rounded-2xl border border-white/5 overflow-hidden">
              <div className="bg-[#1a2026] px-4 py-2 flex justify-between items-center border-b border-white/5">
                <span className="text-xs font-bold text-primary">{listing.author} 님과의 대화방</span>
                <span className="text-[9px] font-mono text-[#d5c4ab]/60">E-mail: {currentUserEmail}</span>
              </div>

              {/* Chat lines view */}
              <div className="flex-grow overflow-y-auto p-4 space-y-3">
                {chatFeed.map((chat, idx) => {
                  const isMe = chat.sender.startsWith('나');
                  return (
                    <div key={idx} className={`flex flex-col ${isMe ? 'items-end' : 'items-start'}`}>
                      <div className="flex items-baseline gap-1.5 mb-0.5">
                        <span className="text-[9px] font-bold text-[#d5c4ab]">{chat.sender}</span>
                        <span className="text-[8px] text-[#d5c4ab]/40 font-mono">{chat.time}</span>
                      </div>
                      <div className={`px-3.5 py-2 rounded-2xl text-xs max-w-[80%] leading-relaxed ${
                        isMe 
                          ? 'bg-primary text-[#412d00] font-medium rounded-tr-none' 
                          : 'bg-[#2f353c]/50 text-white rounded-tl-none border border-white/5'
                      }`}>
                        {chat.text}
                      </div>
                    </div>
                  );
                })}
              </div>

              {/* Msg input footer form */}
              <form onSubmit={handleSendMessage} className="p-2 border-t border-white/5 bg-[#1a2026] flex gap-2">
                <input
                  type="text"
                  placeholder="메시지를 입력하세요..."
                  value={messageText}
                  onChange={(e) => setMessageText(e.target.value)}
                  className="bg-black/30 border border-white/5 rounded-xl px-4 py-2 text-xs text-white placeholder-white/30 focus:outline-none focus:ring-1 focus:ring-primary flex-grow"
                />
                <button
                  type="submit"
                  className="p-2 bg-primary text-[#412d00] hover:bg-[#ff8a00] hover:text-white rounded-xl transition-all active:scale-95"
                >
                  <Send className="w-4 h-4" />
                </button>
              </form>
            </div>
          )}
        </div>

        {/* Modal general footer bar */}
        <div className="p-4 bg-[#0e141a]/95 border-t border-white/5 flex items-center justify-between flex-shrink-0">
          <div className="flex items-center gap-1">
            <button
              onClick={onToggleBookmark}
              className={`flex items-center gap-1.5 px-4 py-2.5 rounded-xl transition-all text-sm font-semibold border ${
                listing.bookmarked
                  ? 'bg-red-500/10 text-red-500 border-red-500/20'
                  : 'bg-[#2f353c]/40 text-[#dde3eb] border-white/5 hover:text-white hover:bg-[#2f353c]'
              }`}
            >
              <Heart className={`w-4 h-4 ${listing.bookmarked ? 'fill-red-500' : ''}`} />
              관심 {listing.bookmarked ? '취소' : '등록'}
            </button>
          </div>

          <div className="flex items-center gap-2">
            <span className="text-xs text-[#d5c4ab] font-mono mr-2 hidden sm:inline">관심 {listing.bookmarksCount + (listing.bookmarked ? 1 : 0)} • 조회 {listing.views + 1}</span>
            <button
              onClick={() => setActiveTab(activeTab === 'info' ? 'chat' : 'info')}
              className="flex items-center gap-1.5 px-5 py-2.5 bg-primary hover:bg-[#ff8a00] text-[#412d00] hover:text-white text-sm font-bold rounded-xl shadow-lg transition-all active:scale-95 cursor-pointer"
            >
              <MessageCircle className="w-4 h-4" />
              {activeTab === 'info' ? '실시간 1:1 채팅하기' : '상세정보 다시보기'}
            </button>
          </div>
        </div>

      </div>
    </div>
  );
}
