import React from 'react';
import { Heart, Eye, MessageSquare, MapPin, Clock } from 'lucide-react';
import { Listing } from '../types';

interface ListingCardProps {
  key?: React.Key;
  listing: Listing;
  onClick: () => void;
  onToggleBookmark: () => void;
}

export default function ListingCard({ listing, onClick, onToggleBookmark }: ListingCardProps) {
  // Determine badge colors based on category
  const badgeClasses: Record<string, string> = {
    flea_market: 'bg-orange-500/10 text-orange-400 border border-orange-500/20',
    jobs: 'bg-blue-500/10 text-blue-400 border border-blue-500/20',
    market: 'bg-yellow-500/10 text-yellow-500 border border-yellow-500/20',
    rental: 'bg-emerald-500/10 text-emerald-400 border border-emerald-500/20',
  };

  const currentBadgeClass = badgeClasses[listing.category] || 'bg-primary/10 text-primary border border-primary/20';

  return (
    <div
      onClick={onClick}
      className="glass-card overflow-hidden group hover:scale-[1.03] hover:shadow-[0_12px_40px_rgba(255,186,32,0.12)] transition-all duration-500 cursor-pointer flex flex-col h-full border border-white/5 hover:border-primary/30"
    >
      <div className="aspect-[4/3] overflow-hidden relative bg-[#161c22]">
        {/* Item image with zoom effect */}
        <img
          alt={listing.title}
          className="w-full h-full object-cover transition-transform duration-700 group-hover:scale-108"
          src={listing.image}
          loading="lazy"
          referrerPolicy="no-referrer"
        />
        
        {/* Gradient overlay to read white text always */}
        <div className="absolute inset-0 bg-gradient-to-t from-black/50 via-transparent to-transparent opacity-0 group-hover:opacity-100 transition-opacity" />

        {/* Board Category Chip inside image */}
        <div className="absolute top-3.5 left-3.5 z-10">
          <span className={`px-2.5 py-1 backdrop-blur-md rounded-md text-[10px] font-bold uppercase tracking-wider ${currentBadgeClass}`}>
            {listing.boardType}
          </span>
        </div>

        {/* Favorite/Bookmark toggle trigger overlay */}
        <button
          onClick={(e) => {
            e.stopPropagation();
            onToggleBookmark();
          }}
          className="absolute top-3.5 right-3.5 z-10 p-2 rounded-full backdrop-blur-md bg-black/40 hover:bg-black/60 transition-colors border border-white/10"
          title={listing.bookmarked ? "관심 목록에서 제거" : "관심 목록에 추가"}
        >
          <Heart
            className={`w-4 h-4 transition-transform active:scale-75 ${
              listing.bookmarked ? 'text-red-500 fill-red-500 scale-110' : 'text-white'
            }`}
          />
        </button>
      </div>

      <div className="p-4 md:p-5 flex flex-col flex-grow justify-between space-y-4">
        <div className="space-y-1.5">
          <h4 className="text-sm md:text-base font-bold text-[#dde3eb] group-hover:text-primary transition-colors line-clamp-1">
            {listing.title}
          </h4>
          <p className="text-xs text-[#d5c4ab]/85 line-clamp-2 leading-relaxed">
            {listing.description}
          </p>
        </div>

        <div className="space-y-3.5 pt-2 border-t border-white/5">
          <div className="flex justify-between items-baseline">
            <span className="text-primary font-bold text-base md:text-lg tracking-tight">
              {listing.priceDisplay}
            </span>
          </div>

          <div className="flex justify-between items-center text-[10px] text-[#d5c4ab]/60 font-mono">
            {/* Left stats */}
            <div className="flex items-center gap-2.5">
              <span className="flex items-center gap-1">
                <Clock className="w-3.5 h-3.5 text-[#d5c4ab]/40" />
                {listing.time}
              </span>
              <span className="flex items-center gap-1">
                <MapPin className="w-3.5 h-3.5 text-primary/60" />
                {listing.location}
              </span>
            </div>

            {/* Right stats */}
            <div className="flex items-center gap-2">
              <span className="flex items-center gap-0.5" title="조회수">
                <Eye className="w-3 h-3 text-[#d5c4ab]/30" />
                {listing.views}
              </span>
              <span className="flex items-center gap-0.5" title="채팅 수">
                <MessageSquare className="w-3 h-3 text-[#d5c4ab]/30" />
                {listing.chatsCount}
              </span>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}
