export type ServiceCategory = 'market' | 'flea_market' | 'jobs' | 'expert' | 'rental' | 'community';

export interface Listing {
  id: string;
  title: string;
  priceDisplay: string;
  priceValue?: number; // optionally numeric for sorting or filtering
  category: ServiceCategory;
  boardType: string; // Display label (e.g., "Flea Market", "Jobs", "Market")
  image: string;
  time: string;
  location: string;
  author: string;
  description: string;
  phone?: string;
  views: number;
  chatsCount: number;
  bookmarksCount: number;
  bookmarked?: boolean;
}

export interface Expert {
  id: string;
  name: string;
  specialty: string;
  agencySymbol: string; // e.g., "workspace_premium"
  image: string;
  rating: number;
  reviewsCount: number;
  bio: string;
  services: string[];
  phone: string;
  email: string;
  location: string;
}

export interface CommunityPost {
  id: string;
  title: string;
  content: string;
  categoryName: string; // e.g., "Local Tips", "Guide", "Events"
  commentsCount: number;
  likes: number;
  views: number;
  date: string; // e.g., "24"
  month: string; // e.g., "JAN"
  author: string;
  liked?: boolean;
  comments?: Array<{
    id: string;
    author: string;
    avatar: string;
    content: string;
    time: string;
  }>;
}

export type Language = 'ko' | 'en' | 'vi';
