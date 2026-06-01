export interface ToastEventDetail {
  message: string;
  title?: string;
  type?: 'success' | 'info' | 'error' | 'warning';
}

export function showToast(message: string, title?: string, type: 'success' | 'info' | 'error' | 'warning' = 'info') {
  const event = new CustomEvent('blues-toast', {
    detail: { message, title, type }
  });
  window.dispatchEvent(event);
}
