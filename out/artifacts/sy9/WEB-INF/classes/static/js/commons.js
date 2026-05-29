// 初始化AJAX对象，兼容所有浏览器
var xmlHttp;

function initAJAX() {
    if (window.XMLHttpRequest) {
        // 现代浏览器（Chrome、Firefox、Edge等）
        xmlHttp = new XMLHttpRequest();
    } else {
        // 兼容IE6/IE5（老浏览器，现在基本不用，但保留兼容性）
        xmlHttp = new ActiveXObject("Microsoft.XMLHTTP");
    }
}