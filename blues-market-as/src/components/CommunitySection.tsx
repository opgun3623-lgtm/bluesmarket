import { useState } from 'react';
import { Calendar, MessageCircle, Heart, ChevronRight, Eye } from 'lucide-react';
import { CommunityPost } from '../types';
import PostDetailModal from './PostDetailModal';
import { showToast } from '../utils/toast';

interface CommunitySectionProps {
  posts: CommunityPost[];
  onAddComment: (postId: string, text: string) => void;
  onLikePost: (postId: string) => void;
  currentUserEmail: string;
}

export default function CommunitySection({ posts, onAddComment, onLikePost, currentUserEmail }: CommunitySectionProps) {
  const [selectedPost, setSelectedPost] = useState<CommunityPost | null>(null);
  const [activeCategory, setActiveCategory] = useState<string>('All');

  const categories = ['All', 'Local Tips', 'Guide', 'Events'];

  const filteredPosts = activeCategory === 'All'
    ? posts
    : posts.filter(p => p.categoryName === activeCategory);

  return (
    <section className="space-y-8 relative z-10 my-12" id="community-section">
      <div className="flex flex-col sm:flex-row sm:items-end justify-between gap-4 px-1">
        <div>
          <h2 className="text-2xl font-bold text-primary tracking-tight">커뮤니티 소식</h2>
          <p className="text-sm text-[#d5c4ab] mt-1">푸꾸옥 현지 교민들과 여행자들의 진짜 살아있는 소식창구</p>
        </div>

        {/* Categories toggles inside community section */}
        <div className="flex flex-wrap gap-1.5 bg-[#161c22]/50 p-1 rounded-xl border border-white/5">
          {categories.map(cat => (
            <button
              key={cat}
              onClick={() => setActiveCategory(cat)}
              className={`px-3 py-1 text-[11px] font-bold rounded-lg transition-all ${
                activeCategory === cat
                  ? 'bg-primary text-[#412d00] shadow-md'
                  : 'text-[#dde3eb]/70 hover:text-white hover:bg-white/5'
              }`}
            >
              {cat === 'All' ? '전체 보기' : cat}
            </button>
          ))}
        </div>
      </div>

      <div className="glass-card overflow-hidden border border-white/5 bg-[#161c22]/50">
        <div className="p-1.5 divide-y divide-white/5">
          {filteredPosts.map((post) => (
            <div
              key={post.id}
              onClick={() => setSelectedPost(post)}
              className="flex items-center gap-4 p-4 md:p-5 hover:bg-white/5 transition-all duration-300 cursor-pointer group"
            >
              {/* Custom Date Badge style matching mockup */}
              <div className="flex-shrink-0 w-14 h-14 bg-primary/10 rounded-2xl flex flex-col items-center justify-center border border-primary/20 shadow-inner group-hover:bg-primary group-hover:border-white/20 transition-all duration-350 select-none">
                <span className="text-[10px] text-primary group-hover:text-on-primary font-bold uppercase tracking-wider">
                  {post.month}
                </span>
                <span className="text-xl font-bold text-white group-hover:text-on-primary font-mono leading-none mt-0.5">
                  {post.date}
                </span>
              </div>

              {/* Title & Metadata layout */}
              <div className="flex-grow min-w-0 space-y-1.5">
                <h4 className="text-sm md:text-base font-semibold text-[#dde3eb] line-clamp-1 group-hover:text-primary transition-colors pr-2">
                  {post.title}
                </h4>
                <div className="flex items-center gap-3 text-[10px] text-[#d5c4ab]/65 font-mono uppercase tracking-widest">
                  <span className="text-primary/95 font-bold">
                    {post.categoryName}
                  </span>
                  <span>•</span>
                  <span className="flex items-center gap-1 normal-case font-medium">
                    <MessageCircle className="w-3.5 h-3.5 text-[#d5c4ab]/40" />
                    {post.commentsCount} comments
                  </span>
                  <span>•</span>
                  <span className="flex items-center gap-1 normal-case font-medium">
                    <Heart className={`w-3.5 h-3.5 ${post.liked ? 'text-red-500 fill-red-500' : 'text-[#d5c4ab]/40'}`} />
                    {post.likes} likes
                  </span>
                </div>
              </div>

              {/* Action Chevron icon */}
              <div className="flex-shrink-0 text-[#d5c4ab]/45 group-hover:text-primary group-hover:translate-x-1.5 transition-all">
                <ChevronRight className="w-5 h-5" />
              </div>
            </div>
          ))}

          {filteredPosts.length === 0 && (
            <div className="py-12 text-center text-xs text-[#d5c4ab]/60">
              해당 카테고리에 현재 등록된 커뮤니티 게시글이 없습니다.
            </div>
          )}
        </div>

        {/* View all button resets category tab */}
        <button
          onClick={() => {
            setActiveCategory('All');
            showToast('등록된 가이드 및 꿀정보들을 편히 살펴보세요.', '블루스 라운지 커뮤니티 연동 완료', 'success');
          }}
          className="w-full py-4.5 bg-white/3 text-[11px] text-[#d5c4ab] font-bold tracking-[0.2em] hover:bg-primary/10 hover:text-primary transition-all border-t border-white/5 uppercase font-mono"
        >
          View All News / 커뮤니티 수속 갱신
        </button>
      </div>

      {/* Community post reader modal */}
      {selectedPost && (
        <PostDetailModal
          post={selectedPost}
          onClose={() => setSelectedPost(null)}
          onAddComment={(text) => onAddComment(selectedPost.id, text)}
          onLike={() => onLikePost(selectedPost.id)}
          currentUserEmail={currentUserEmail}
        />
      )}
    </section>
  );
}
