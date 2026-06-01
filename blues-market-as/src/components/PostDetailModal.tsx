import React, { useState } from 'react';
import { X, Heart, Eye, MessageCircle, Send, User } from 'lucide-react';
import { CommunityPost } from '../types';

interface PostDetailModalProps {
  post: CommunityPost;
  onClose: () => void;
  onAddComment: (text: string) => void;
  onLike: () => void;
  currentUserEmail: string;
}

export default function PostDetailModal({ post, onClose, onAddComment, onLike, currentUserEmail }: PostDetailModalProps) {
  const [commentText, setCommentText] = useState('');

  const handleSendComment = (e: React.FormEvent) => {
    e.preventDefault();
    if (!commentText.trim()) return;
    onAddComment(commentText);
    setCommentText('');
  };

  const authorInitials = post.author ? post.author.substring(0, 2) : '블';

  return (
    <div className="fixed inset-0 z-50 flex items-center justify-center p-4 bg-[#0e141a]/93 backdrop-blur-md overflow-y-auto animate-fade-in">
      <div className="absolute inset-0 cursor-default" onClick={onClose} />

      <div className="relative w-full max-w-2xl glass-card bg-[#161c22]/98 border border-primary/20 shadow-[0_20px_50px_rgba(255,186,32,0.2)] overflow-hidden rounded-3xl z-10 flex flex-col max-h-[85vh]">
        
        {/* Close Button top-right */}
        <button
          onClick={onClose}
          className="absolute top-4 right-4 z-20 p-2 text-[#dde3eb]/70 hover:text-primary bg-black/40 hover:bg-black/60 rounded-full border border-white/5 transition-all cursor-pointer"
        >
          <X className="w-5 h-5" />
        </button>

        {/* Header section with Author Details */}
        <div className="p-6 pb-4 border-b border-white/5 flex items-center gap-4 bg-[#0e141a]/30 pr-12 flex-shrink-0">
          <div className="w-12 h-12 rounded-xl bg-primary/10 border border-primary/20 flex items-center justify-center font-bold text-primary select-none text-sm">
            {authorInitials}
          </div>
          <div className="space-y-1">
            <span className="px-2 py-0.5 bg-primary/10 text-primary border border-primary/20 rounded font-mono text-[9px] font-bold uppercase tracking-widest">
              {post.categoryName}
            </span>
            <div className="flex items-center gap-2 text-xs text-[#d5c4ab]/80 pt-0.5">
              <span className="font-semibold text-white">{post.author}</span>
              <span>•</span>
              <span className="font-mono text-[10px]">{post.month} {post.date}</span>
            </div>
          </div>
        </div>

        {/* Scrollable post content and comments */}
        <div className="overflow-y-auto flex-grow p-6 space-y-6">
          <div className="space-y-4">
            <h3 className="text-xl md:text-2xl font-bold text-[#dde3eb] leading-snug">
              {post.title}
            </h3>
            <p className="text-sm md:text-base text-[#dde3eb]/90 leading-relaxed whitespace-pre-wrap font-normal">
              {post.content}
            </p>
          </div>

          <div className="flex items-center gap-4 pt-4 border-t border-white/5">
            <button
              onClick={onLike}
              className={`flex items-center gap-1.5 px-3 py-1.5 rounded-lg text-xs font-bold transition-all border ${
                post.liked
                  ? 'bg-red-500/15 text-red-500 border-red-500/30'
                  : 'bg-white/5 text-[#dde3eb]/70 border-white/5 hover:text-white'
              }`}
            >
              <Heart className={`w-4 h-4 ${post.liked ? 'fill-red-500 text-red-500' : ''}`} />
              추천 {post.likes}
            </button>
            <span className="text-[11px] text-[#d5c4ab]/60 font-mono flex items-center gap-1">
              <MessageCircle className="w-4 h-4" />
              댓글 {post.comments?.length || post.commentsCount}개
            </span>
          </div>

          {/* Comments Section */}
          <div className="space-y-4 pt-2">
            <h4 className="text-xs font-bold uppercase tracking-widest text-primary/80">댓글 주소 ({post.comments?.length || 0})</h4>
            <div className="space-y-3.5">
              {post.comments?.map((comment) => (
                <div key={comment.id} className="flex gap-3 items-start p-3 rounded-xl bg-white/2 border border-white/5">
                  <div className="w-8 h-8 rounded-full bg-[#2f353c] border border-white/10 overflow-hidden flex-shrink-0 flex items-center justify-center">
                    {comment.avatar ? (
                      <img alt={comment.author} className="w-full h-full object-cover" src={comment.avatar} referrerPolicy="no-referrer" />
                    ) : (
                      <User className="w-4 h-4 text-[#d5c4ab]" />
                    )}
                  </div>
                  <div className="space-y-1 text-xs">
                    <div className="flex items-baseline gap-2">
                      <span className="font-bold text-[#dde3eb]">{comment.author}</span>
                      <span className="text-[9px] text-[#d5c4ab]/40 font-mono">{comment.time}</span>
                    </div>
                    <p className="text-[#dde3eb]/80 leading-relaxed font-normal">
                      {comment.content}
                    </p>
                  </div>
                </div>
              ))}

              {(!post.comments || post.comments.length === 0) && (
                <div className="py-6 text-center text-xs text-[#d5c4ab]/40">
                  첫 번째 댓글을 작성하여 동네 온기를 나누어 보세요!
                </div>
              )}
            </div>
          </div>
        </div>

        {/* Comment Send Form Footer */}
        <div className="p-4 bg-[#0e141a]/95 border-t border-white/5 flex-shrink-0">
          <form onSubmit={handleSendComment} className="flex gap-2">
            <input
              type="text"
              required
              placeholder="따뜻한 댓글 한 줄로 생각을 공유해 보세요..."
              value={commentText}
              onChange={(e) => setCommentText(e.target.value)}
              className="bg-black/30 border border-white/5 rounded-xl px-4 py-2.5 text-xs text-white placeholder-white/30 focus:outline-none focus:ring-1 focus:ring-primary flex-grow"
            />
            <button
              type="submit"
              className="px-4 py-2.5 bg-primary text-[#412d00] hover:bg-[#ff8a00] hover:text-white rounded-xl transition-all font-bold text-xs flex items-center gap-1"
            >
              <Send className="w-3.5 h-3.5" />
              등록
            </button>
          </form>
        </div>

      </div>
    </div>
  );
}
