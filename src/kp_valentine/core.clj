(ns kp-valentine.core
  (:require
   [ring.adapter.jetty :refer [run-jetty]]
   [ring.middleware.resource :refer [wrap-resource]]
   [ring.middleware.content-type :refer [wrap-content-type]]
   [ring.middleware.not-modified :refer [wrap-not-modified]]
   [hiccup.page :refer [html5]]
   [ring.util.codec :refer [form-decode]]))

(def music-src "/serendipity.mp3") ;; OR a royalty-free placeholder URL

(def whatsapp-link "https://wa.me/?text=I%20said%20YES%20💜%20Borahae%20😍")

(defn page [name]
  (html5
   [:head
 [:meta {:charset "UTF-8"}]
 [:title "Borahae 💜"]
 [:style "
    title{
      font-size: 2.5rem;
      color: #e6ccff;
    }
   body {
     font-family: 'Arial', sans-serif;
     background: linear-gradient(135deg, #9013e9, #e873e2);
     height: 100vh;
     margin: 0;
     display: flex;
     flex-direction: column;
     align-items: center;
     justify-content: center;
     color: white;
   }
   .card {
     background: rgba(0,0,0,0.35);
     padding: 35px;
     border-radius: 30px;
     text-align: center;
     box-shadow: 0 20px 50px rgba(0,0,0,0.5);
     position: relative;
     width: 400px;
   }
   img {
     width: 100%;
     border-radius: 20px;
     margin-bottom: 15px;
   }
   h1 {
     color: #e6ccff;
   }
   button {
     font-size: 18px;
     padding: 12px 28px;
     border-radius: 30px;
     border: none;
     cursor: pointer;
     margin: 10px;
   }
   .yes {
     background: #7f3fbf;
     color: white;
   }
   .no {
     background: #333;
     color: white;
     position: absolute;
   }
   .flip-container {
        perspective: 1000px;
      }
    
    .flip-card {
        width: 90px;
        height: 90px;
        transition: transform 0.6s;
        transform-style: preserve-3d;
        position: relative;
      }

      .flip-container:hover .flip-card {
        transform: rotateY(180deg);
      }

      .flip-front, .flip-back {
        position: absolute;
        width: 100%;
        height: 100%;
        backface-visibility: hidden;
        border-radius: 15px;
        display: flex;
        align-items: center;
        justify-content: center;
        box-shadow: 0 6px 15px rgba(0,0,0,0.4);
        font-size: 14px;
        text-align: center;
      }

      .flip-front {
        background-size: cover;
        background-position: center;
      }

      .flip-back {
        background: #7f3fbf;
        color: white;
        transform: rotateY(180deg);
      }
   .photo-stage {
  position: relative;
  width: 100%;
  height: 220px;
  margin-bottom: 20px;
}

.bg-photo {
  background-image: url('/Image_1.jpeg');
  background-size: cover;
  background-position: center;
  width: 100%;
  height: 100%;
  border-radius: 25px;
  filter: brightness(0.75);
}

.photo-stage { display: flex; height: 220px; justify-content: center; flex-wrap: wrap; margin-bottom: 20px; }
    

.heart {
  position: absolute;
  top: 50%;
  left: 50%;
  width: 120px;
  height: 120px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 6rem;  /* big enough to fill div */
  line-height: 1;
  transform: translate(-50%, -50%);
  z-index: 3;
  animation: pulse 2s infinite;
}


.heart::before,
.heart::after {
  content: "";
  position: absolute;
  width: 120px;
  height: 120px;
  background: #7f3fbf;
  border-radius: 50%;
}

.heart::before {
  top: -60px;
  left: 0;
}

.heart::after {
  left: 60px;
  top: 0;
}

.small {
  position: absolute;
  height: 70px;
  border-radius: 15px;
  object-fit: cover;
  box-shadow: 0 6px 15px rgba(0,0,0,0.4);
  animation: float 4s ease-in-out infinite;
}

.pic1 { top: -10px; left: -10px; }
.pic2 { bottom: -10px; right: -5px; animation-delay: 1s; }
.pic3 { right: -15px; animation-delay: 2s; }
.pic4 { bottom: 15px; left: -15px; animation-delay: 3s; }

@keyframes float {
  0%, 100% { transform: translateY(0); }
  50% { transform: translateY(-8px); }
}

@keyframes pulse {
  0% { transform: translate(-50%, -50%) scale(1) rotate(-45deg); }
  50% { transform: translate(-50%, -50%) scale(1.1) rotate(-45deg); }
  100% { transform: translate(-50%, -50%) scale(1) rotate(-45deg); }
}
 "]]

   [:body
    ;; 🎵 AUTOPLAY (MUTED) — browser safe
    [:audio {:id "music" :autoplay true :loop true :muted true}
      [:source {:src music-src :type "audio/mpeg"}]]

    [:h1.header "Borahae 💜"]

    [:div.card
     [:div.photo-stage
 [:div.heart
 "💜 "]
[:div.flip-container.small.pic1
  [:div.flip-card
    [:div.flip-front {:style "background-image:url('/image1.jpeg');"}]
    [:div.flip-back "You are my special person"]]]
[:div.flip-container.small.pic2
  [:div.flip-card
    [:div.flip-front {:style "background-image:url('/image2.jpeg');"}]
    [:div.flip-back "I’ll cherish you and stand by you for a long time"]]]
[:div.flip-container.small.pic3
  [:div.flip-card
    [:div.flip-front {:style "background-image:url('/image3.jpeg');"}]
    [:div.flip-back "You’re my forever color in my life"]]]
[:div.flip-container.small.pic4
  [:div.flip-card
    [:div.flip-front {:style "background-image:url('/image4.jpeg');"}]
    [:div.flip-back "Always and forever"]]]
]

     [:h1 (str "Hey " name " ")]
     [:p "Like some Korean guys once says, some connections are meant to be forever. Thank you for being my comfort, my joy, and my purple."]
     [:p "With that being said..."]

     [:h1 "Will you be my Valentine?"]

     ;; 💜 YES
     [:button.yes
      {:onclick (str "
        confetti({
          particleCount: 350,
          spread: 160,
          colors: ['#7f3fbf', '#b57edc', '#ffffff'],
          origin: { y: 0.6 }
        });

        setTimeout(() => {
          window.location.href = '" whatsapp-link "';
        }, 3500);
      ")}
      "YES 💜"]

     ;; 😈 NO
     [:button.no
      {:id "noBtn"
       :onmouseover "
         const btn = document.getElementById('noBtn');
         btn.style.left = Math.random() * 240 + 'px';
         btn.style.top  = Math.random() * 160 + 'px';
       "}
      "NO 😢"]]

    ;; 🎉 Confetti
    [:script {:src "https://cdn.jsdelivr.net/npm/canvas-confetti@1.6.0/dist/confetti.browser.min.js"}]

    [:script "
  const music = document.getElementById('music');

  function enableSound() {
    if (music.muted) {
      music.muted = false;
      music.play();
    }
    document.removeEventListener('click', enableSound);
    document.removeEventListener('touchstart', enableSound);
  }

  document.addEventListener('click', enableSound);
  document.addEventListener('touchstart', enableSound);
"]


    [:script "
      const noBtn = document.getElementById('noBtn');
      noBtn.style.left = '40%';
      noBtn.style.top  = '80%';
    "]]))

(defn handler [req]
  (let [params (some-> req :query-string form-decode)
        name   (get params "name" "Kopano")]
    {:status 200
     :headers {"Content-Type" "text/html; charset=UTF-8"}
     :body (page name)}))

(def app
  (-> handler
      (wrap-resource "public")   ;; serves /serendipity.mp3 & images
      (wrap-content-type)
      (wrap-not-modified)))

(defn -main []
  (run-jetty app {:port 3000 :join? false})
  (println "💜 BTS Valentine running on http://localhost:3000"))
