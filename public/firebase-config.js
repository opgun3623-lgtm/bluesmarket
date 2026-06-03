export const firebaseConfig = {
  apiKey: "AIzaSyDO2Zu5CpVWNtyd1P3k7BPIDmr5aAGkls8",
  authDomain: "bluesmarkte.firebaseapp.com",
  projectId: "bluesmarkte",
  storageBucket: "bluesmarkte.firebasestorage.app",
  messagingSenderId: "266665895894",
  appId: "1:266665895894:web:fe71e645551e1bbcbba677",
  measurementId: "G-69HNSF1QTS",
  databaseURL: "https://bluesmarkte-default-rtdb.firebaseio.com"
};

export function getLocalUser() {
  try {
    return JSON.parse(localStorage.getItem('bm_user'));
  } catch { return null; }
}
