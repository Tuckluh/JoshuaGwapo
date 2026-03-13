// ── Enable Next button when an option is selected ────────────
document.addEventListener('DOMContentLoaded', () => {
  const radios  = document.querySelectorAll('.option-radio');
  const nextBtn = document.getElementById('nextBtn');

  if (radios.length && nextBtn) {
    radios.forEach(radio => {
      radio.addEventListener('change', () => {
        nextBtn.disabled = false;
        nextBtn.style.animation = 'none';
        // tiny bounce to draw attention
        requestAnimationFrame(() => {
          nextBtn.style.animation = 'btnPop 0.25s ease both';
        });
      });
    });
  }

  // Stagger review items on results page
  document.querySelectorAll('.review-item').forEach((el, i) => {
    el.style.animationDelay = `${i * 0.07}s`;
    el.style.opacity = '0';
    el.style.animation = `slideUp 0.4s ease ${i * 0.07}s both`;
  });

  // Animate the score ring on results page
  const ringFill = document.querySelector('.ring-fill');
  if (ringFill) {
    // The inline style is set server-side; just trigger a reflow to animate
    const offset = ringFill.style.strokeDashoffset;
    ringFill.style.strokeDashoffset = '326';
    requestAnimationFrame(() => {
      requestAnimationFrame(() => {
        ringFill.style.transition = 'stroke-dashoffset 1.2s cubic-bezier(0.4,0,0.2,1) 0.3s';
        ringFill.style.strokeDashoffset = offset;
      });
    });
  }
});

// Inject keyframe for button pop
const style = document.createElement('style');
style.textContent = `
  @keyframes btnPop {
    0%   { transform: scale(1); }
    50%  { transform: scale(1.04); }
    100% { transform: scale(1); }
  }
`;
document.head.appendChild(style);
