let loadingPromise

function appendScript(src) {
  return new Promise((resolve, reject) => {
    const script = document.createElement('script')
    script.src = src
    script.async = true
    script.onload = resolve
    script.onerror = reject
    document.head.appendChild(script)
  })
}

export async function loadEcharts() {
  if (typeof window === 'undefined') {
    return null
  }

  if (window.echarts) {
    return window.echarts
  }

  if (!loadingPromise) {
    loadingPromise = appendScript('https://cdn.jsdelivr.net/npm/echarts@5.5.1/dist/echarts.min.js')
      .catch(() => appendScript('https://unpkg.com/echarts@5.5.1/dist/echarts.min.js'))
      .then(() => window.echarts)
  }

  return loadingPromise
}
