/**
 * @license
 * SPDX-License-Identifier: Apache-2.0
 */

import { useState, useEffect } from 'react';
import { Search, Plus, Sparkles, Filter, ChevronRight, MessageSquare, Info, Star } from 'lucide-react';
import { Listing, Expert, CommunityPost, Language, ServiceCategory } from './types';
import { INITIAL_LISTINGS, INITIAL_EXPERTS, INITIAL_COMMUNITY } from './initialData';

// Component imports
import Navbar from './components/Navbar';
import Hero from './components/Hero';
import ServiceGrid from './components/ServiceGrid';
import CanvasParticles from './components/CanvasParticles';
import ListingCard from './components/ListingCard';
import ListingDetailModal from './components/ListingDetailModal';
import ExpertSection from './components/ExpertSection';
import CommunitySection from './components/CommunitySection';
import CreateModal from './components/CreateModal';
import BottomNav from './components/BottomNav';

export default function App() {
  // Translate current session language (Defaults to Korean)
  const [lang, setLang] = useState<Language>('ko');

  // Interactive local states loaded from Local Storage or defaults
  const [listings, setListings] = useState<Listing[]>(() => {
    const saved = localStorage.getItem('blues_listings');
    return saved ? JSON.parse(saved) : INITIAL_LISTINGS;
  });

  const [communityPosts, setCommunityPosts] = useState<CommunityPost[]>(() => {
    const saved = localStorage.getItem('blues_posts');
    return saved ? JSON.parse(saved) : INITIAL_COMMUNITY;
  });

  const [experts, setExperts] = useState<Expert[]>(INITIAL_EXPERTS);

  // Filter search queries & active filter tab
  const [searchQuery, setSearchQuery] = useState('');
  const [activeTab, setActiveTab] = useState<string>('all'); // 'all', 'market', 'flea_market', 'jobs', 'expert', 'rental', 'community'

  // Modals state management
  const [activeListing, setActiveListing] = useState<Listing | null>(null);
  const [createOpen, setCreateOpen] = useState(false);

  // Custom Toast notifications state replacing standard window alerts (essential for native wrappers/Android webviews)
  interface ActiveToast {
    id: string;
    message: string;
    title?: string;
    type?: 'success' | 'info' | 'error' | 'warning';
  }
  const [toasts, setToasts] = useState<ActiveToast[]>([]);

  useEffect(() => {
    const handleToastEvent = (e: Event) => {
      const customEvent = e as CustomEvent<any>;
      const { message, title, type } = customEvent.detail || {};
      const newToast: ActiveToast = {
        id: `toast-${Date.now()}-${Math.random()}`,
        message,
        title,
        type: type || 'info'
      };
      
      setToasts(prev => [...prev, newToast]);

      // Dismiss automatically after 4 seconds
      setTimeout(() => {
        setToasts(prev => prev.filter(t => t.id !== newToast.id));
      }, 4000);
    };

    window.addEventListener('blues-toast', handleToastEvent as EventListener);
    return () => {
      window.removeEventListener('blues-toast', handleToastEvent as EventListener);
    };
  }, []);

  // Sync to localStorage
  useEffect(() => {
    localStorage.setItem('blues_listings', JSON.stringify(listings));
  }, [listings]);

  useEffect(() => {
    localStorage.setItem('blues_posts', JSON.stringify(communityPosts));
  }, [communityPosts]);

  // Handler: Bookmarks / Favorites toggling
  const handleToggleBookmark = (id: string) => {
    setListings(prev =>
      prev.map(item => {
        if (item.id === id) {
          const updatedBookmarked = !item.bookmarked;
          const delta = updatedBookmarked ? 1 : -1;
          return {
            ...item,
            bookmarked: updatedBookmarked,
            bookmarksCount: Math.max(0, item.bookmarksCount + delta)
          };
        }
        return item;
      })
    );
    
    // Update currently opened detail modal state if applicable
    if (activeListing && activeListing.id === id) {
      setActiveListing(prev => {
        if (!prev) return null;
        const updatedBookmarked = !prev.bookmarked;
        const delta = updatedBookmarked ? 1 : -1;
        return {
          ...prev,
          bookmarked: updatedBookmarked,
          bookmarksCount: Math.max(0, prev.bookmarksCount + delta)
        };
      });
    }
  };

  // Handler: Community comments adding
  const handleAddComment = (postId: string, text: string) => {
    setCommunityPosts(prev =>
      prev.map(post => {
        if (post.id === postId) {
          const newComment = {
            id: `c-new-${Date.now()}`,
            author: '나 (독자)',
            avatar: 'https://lh3.googleusercontent.com/aida-public/AB6AXuBo7oNo8R9FNpcwE2l-tvcemfxa8WhGzmOMfIvE9RVRgcU_98_HF3KTqx33SUlmqK6K9odHukE1UDADh5XeB4aUaLAF3JtnYIa_j7f81DApGmk9DV-Ku_GK7j7HqjQkAUrsq5fVPBAqQLeYdwp2cenrCZ9SuWTDbS5eCYPLeXRMsbI8_QeoT112rh9f1yJq5vjTQj9sBGx7ExZoC8jLTKNOIqgXphqkKbh2XaWQqwJwfgoaqwRyt01gsPqDSiFi2EEVtXgVH6dC9vU',
            content: text,
            time: '방금 전'
          };
          return {
            ...post,
            commentsCount: post.commentsCount + 1,
            comments: [...(post.comments || []), newComment]
          };
        }
        return post;
      })
    );
  };

  // Handler: Community post list upvoting likes
  const handleLikePost = (postId: string) => {
    setCommunityPosts(prev =>
      prev.map(post => {
        if (post.id === postId) {
          const updatedLiked = !post.liked;
          const delta = updatedLiked ? 1 : -1;
          return {
            ...post,
            liked: updatedLiked,
            likes: Math.max(0, post.likes + delta)
          };
        }
        return post;
      })
    );
  };

  // Handler: Save newly created Market/Flea Trade items
  const handleSaveListing = (data: {
    title: string;
    description: string;
    priceDisplay: string;
    category: ServiceCategory;
    boardType: string;
    location: string;
    author: string;
    image: string;
  }) => {
    const newListing: Listing = {
      id: `l-user-${Date.now()}`,
      title: data.title,
      description: data.description,
      priceDisplay: data.priceDisplay,
      category: data.category,
      boardType: data.boardType,
      location: data.location,
      author: data.author,
      image: data.image,
      time: '방금 전',
      views: 1,
      chatsCount: 0,
      bookmarksCount: 0,
      bookmarked: false,
      phone: '+84 921 555 777'
    };

    setListings(prev => [newListing, ...prev]);
  };

  // Handler: Save newly created forum news posts
  const handleSavePost = (data: {
    title: string;
    content: string;
    categoryName: string;
    author: string;
  }) => {
    const newPost: CommunityPost = {
      id: `p-user-${Date.now()}`,
      title: data.title,
      content: data.content,
      categoryName: data.categoryName,
      commentsCount: 0,
      likes: 0,
      views: 1,
      date: new Date().getDate().toString(),
      month: new Date().toLocaleString('en-US', { month: 'short' }).toUpperCase(),
      author: data.author,
      liked: false,
      comments: []
    };

    setCommunityPosts(prev => [newPost, ...prev]);
  };

  // Switch content categories based on clicks
  const handleSelectCategoryFromGrid = (cat: ServiceCategory) => {
    setActiveTab(cat);
    // Smooth scroll down to lists block
    const target = document.getElementById('listings-focus-anchor');
    if (target) {
      target.scrollIntoView({ behavior: 'smooth', block: 'start' });
    }
  };

  // Filter listings by active category and search input queries
  const filteredListings = listings.filter((item) => {
    const matchesCategory = activeTab === 'all' || item.category === activeTab;
    const matchesSearch = 
      item.title.toLowerCase().includes(searchQuery.toLowerCase()) ||
      item.description.toLowerCase().includes(searchQuery.toLowerCase()) ||
      item.location.toLowerCase().includes(searchQuery.toLowerCase());
    return matchesCategory && matchesSearch;
  });

  return (
    <div className="relative min-h-screen bg-[#0e141a] text-white">
      
      {/* Immersive glowing background ambient lights */}
      <div className="absolute top-0 inset-x-0 h-[800px] bg-gradient-to-b from-primary/10 via-transparent to-transparent pointer-events-none select-none" />
      <div className="absolute bottom-40 left-[-400px] w-[800px] h-[800px] bg-radial-gradient from-[#ff8a00]/5 via-transparent to-transparent pointer-events-none select-none rounded-full" />
      
      {/* Canvas-particle dynamic tropical dust glow background */}
      <CanvasParticles />

      {/* Top Navbar */}
      <Navbar
        currentLang={lang}
        onLangChange={setLang}
        onTabChange={setActiveTab}
        activeTab={activeTab}
      />

      {/* Main Container */}
      <main className="pt-16 pb-36 max-w-7xl mx-auto px-4 md:px-8 relative z-10">
        
        {/* Immersive Sunset Hero */}
        <Hero currentLang={lang} />

        {/* Dynamic Categories Grid Selector */}
        <ServiceGrid 
          onSelectCategory={handleSelectCategoryFromGrid} 
          activeCategory={activeTab} 
        />

        {/* Global Search Interface with Premium Blur Glass aesthetics */}
        <section className="my-8 max-w-2xl mx-auto px-2 relative z-10" id="listings-focus-anchor">
          <div className="glass-card p-2 border border-primary/20 bg-[#161c22]/90 flex items-center gap-3 shadow-[0_8px_30px_rgba(255,186,32,0.06)] scale-102">
            <div className="p-2.5 bg-primary/15 rounded-xl border border-primary/20 text-primary">
              <Search className="w-5 h-5" />
            </div>
            <input
              type="text"
              placeholder="푸꾸옥 시내, 로컬 직거래 물품 및 전문가 소식을 검색하세요..."
              value={searchQuery}
              onChange={(e) => setSearchQuery(e.target.value)}
              className="bg-transparent border-none text-sm text-[#dde3eb] placeholder-[#d5c4ab]/60 focus:outline-none flex-grow w-full py-1"
            />
            {searchQuery && (
              <button
                onClick={() => setSearchQuery('')}
                className="text-xs font-bold text-primary hover:opacity-100 opacity-60 px-2 cursor-pointer focus:outline-none"
              >
                지우기
              </button>
            )}
          </div>
        </section>

        {/* List layouts filtering anchor title */}
        {activeTab !== 'community' && activeTab !== 'expert' && (
          <section className="space-y-8 my-10 relative z-10">
            <div className="flex justify-between items-end px-1">
              <div>
                <h2 className="text-2xl font-bold text-primary tracking-tight">
                  {activeTab === 'all' ? '인기 거래 목록' : `${activeTab === 'market' ? '로컬 마켓' : activeTab === 'flea_market' ? '이웃 중고거래' : activeTab === 'jobs' ? '일자리 매칭' : '자전거/차량 렌탈'} 목록`}
                </h2>
                <p className="text-sm text-[#d5c4ab] mt-1">
                  지금 푸꾸옥에서 가장 핫하고 신선한 실시간 아이템
                </p>
              </div>

              {/* Reset category filters buttons */}
              {activeTab !== 'all' && (
                <button
                  onClick={() => setActiveTab('all')}
                  className="text-primary font-bold text-sm bg-primary/10 border border-primary/20 hover:bg-primary/20 px-3 py-1.5 rounded-lg transition-all flex items-center gap-1 cursor-pointer"
                >
                  전체 목록 홈으로 복귀
                </button>
              )}
            </div>

            {/* Popular Items Cards Grid */}
            <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-6">
              {filteredListings.map((item) => (
                <ListingCard
                  key={item.id}
                  listing={item}
                  onClick={() => setActiveListing(item)}
                  onToggleBookmark={() => handleToggleBookmark(item.id)}
                />
              ))}

              {filteredListings.length === 0 && (
                <div className="col-span-full py-16 text-center text-xs text-[#d5c4ab]/60 glass-card p-8 border border-white/5 bg-[#161c22]/30">
                  현재 입력하신 검색어 또는 선택 조건에 일치하는 거래 아이템이 없습니다.
                  <br />
                  <span className="text-[10px] text-primary mt-1 block">아래의 우측 황금빛 (+) 버튼을 통해 첫 판매 제안을 등록해 보세요!</span>
                </div>
              )}
            </div>
          </section>
        )}

        {/* Experts Directory display layout */}
        {(activeTab === 'all' || activeTab === 'expert') && (
          <ExpertSection
            experts={experts}
            currentUserEmail="opgun3623@gmail.com"
          />
        )}

        {/* Community forums board display layout */}
        {(activeTab === 'all' || activeTab === 'community') && (
          <CommunitySection
            posts={communityPosts}
            onAddComment={handleAddComment}
            onLikePost={handleLikePost}
            currentUserEmail="opgun3623@gmail.com"
          />
        )}

        {/* Mini information footer help guidelines */}
        <footer className="mt-16 pt-8 border-t border-white/5 text-center text-xs text-[#d5c4ab]/40 space-y-2 pb-24 md:pb-12">
          <p className="font-mono">© 2026 BLUES MARKET. All Rights Reserved. Phu Quoc District, Kien Giang, Vietnam.</p>
          <div className="flex justify-center gap-4 text-[10px] font-semibold divide-x divide-white/10 text-primary/60">
            <span className="px-2">회원 정보: opgun3623@gmail.com</span>
            <span className="px-2">프리미엄 로컬 제휴문의: partner@blues.phuquoc</span>
            <span className="px-2">정치 및 정강 수속 가이드라인 정찰제 보증</span>
          </div>
        </footer>

      </main>

      {/* Floating Action Button (FAB) (+) with premium solar gold gradients and hard dropshadows */}
      <div className="fixed right-6 bottom-32 md:right-8 md:bottom-12 z-40">
        <button
          onClick={() => setCreateOpen(true)}
          className="w-16 h-16 md:w-18 md:h-18 rounded-3xl bg-gradient-to-tr from-primary to-[#ff8a00] flex items-center justify-center text-[#412d00] hover:text-white shadow-[0_12px_40px_-5px_rgba(255,186,32,0.55)] hover:scale-108 active:scale-95 transition-all border border-white/20 cursor-pointer duration-300"
          title="소식/거래 등록하기"
        >
          <Plus className="w-8 h-8 font-extrabold stroke-[2.5]" />
        </button>
      </div>

      {/* Mobile Persistent Luxury Bottom Navigation overlay bar */}
      <BottomNav
        activeTab={activeTab}
        onTabChange={setActiveTab}
      />

      {/* Overlay Modal: Show specific full trade item sheet details */}
      {activeListing && (
        <ListingDetailModal
          listing={activeListing}
          onClose={() => setActiveListing(null)}
          onToggleBookmark={() => handleToggleBookmark(activeListing.id)}
          currentUserEmail="opgun3623@gmail.com"
        />
      )}

      {/* Overlay Modal: Form to create/add new listing or post */}
      {createOpen && (
        <CreateModal
          onClose={() => setCreateOpen(false)}
          onSaveListing={handleSaveListing}
          onSavePost={handleSavePost}
        />
      )}

      {/* Premium Stackable Toast Notifications replacing standard alert dialogs */}
      <div className="fixed top-24 left-1/2 -translate-x-1/2 z-50 flex flex-col gap-3 w-full max-w-sm px-4 pointer-events-none">
        {toasts.map((t) => {
          let typeColor = 'from-primary/20 to-amber-500/20 border-primary/30 text-primary';
          if (t.type === 'success') {
            typeColor = 'from-emerald-500/20 to-teal-500/20 border-emerald-500/30 text-emerald-400';
          } else if (t.type === 'error' || t.type === 'warning') {
            typeColor = 'from-rose-500/20 to-orange-500/20 border-rose-500/30 text-rose-400';
          }
          return (
            <div
              key={t.id}
              className={`pointer-events-auto flex flex-col p-4 rounded-2xl bg-[#161c22]/95 backdrop-blur-md shadow-[0_8px_32px_rgba(0,0,0,0.5)] border bg-gradient-to-r ${typeColor} transition-all transform duration-300`}
            >
              <div className="flex items-center justify-between">
                <span className="font-bold text-xs uppercase tracking-widest">{t.title || 'Notification'}</span>
                <button 
                  onClick={() => setToasts(prev => prev.filter(item => item.id !== t.id))}
                  className="text-white/40 hover:text-white/80 transition-colors text-xs ml-3 focus:outline-none"
                >
                  ✕
                </button>
              </div>
              <p className="text-xs text-[#dde3eb] mt-1.5 whitespace-pre-line leading-relaxed font-semibold">
                {t.message}
              </p>
            </div>
          );
        })}
      </div>

    </div>
  );
}
