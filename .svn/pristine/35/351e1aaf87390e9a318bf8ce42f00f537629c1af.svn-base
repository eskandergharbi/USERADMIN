import '@polymer/polymer/lib/elements/custom-style.js';

const $_documentContainer = document.createElement('template');

$_documentContainer.innerHTML = `<dom-module id="nepfn-login-overlay-theme" theme-for="vaadin-login-overlay-wrapper">
  <template>
    <style>
      [part="overlay"]{
      	background: #42587e; 
      }
      
      [part="brand"] {      	
      	background: background: var(--lumo-base-color) linear-gradient(var(--lumo-tint-5pct), var(--lumo-tint-5pct));
        background-image: url(./images/nuiva-without-background.png);
        background-size: contain;
        background-repeat: no-repeat;
        min-height: calc(var(--lumo-size-xs) * 6);
        /* padding:0; */
        /* spacing:0; */ 
      }
      
      [part="description"] {        
      	color: #42587e;
      	font-weight: bold;
      	/* font-family: sans-serif; */
      	font-size: var(--lumo-font-size-l);
      	
      }      
    </style>
  </template>
</dom-module>

<dom-module id="nepfn-login-form-theme" theme-for="vaadin-login-form-wrapper">
  <template>
    <style>     
      [part="form-title"] {     
        color: #42587e;
        font-size: var(--lumo-font-size-l);
      }
    </style>
  </template>
</dom-module>

<dom-module id="nep-vaadin-crud-theme" theme-for="vaadin-crud">
  <template>
    <style>
		:host(.crud-split-view) [part~="toolbar"] {
          order: -1;
        }
		
		[part~="toolbar"] {
          padding: var(--lumo-space-xs) var(--lumo-space-xs);
        }

		:host(.crud-no-toolbar) [part~="toolbar"] {
		  display: none;
        }
		

    </style>
  </template>
</dom-module>
<dom-module id="nepfn-menu-theme" theme-for="vaadin-context-menu-overlay">
  <template>
    <style>
		[part~="content"] {
         background-color: #92b6db;
		 --lumo-primary-color: #92b6db;
		 color:white;
		 font-weight:bold;
        }
    </style>
  </template>
</dom-module>

<dom-module id="nepfn-menu-bar" theme-for="vaadin-menu-bar">
  <template>
    <style>
      [part$="button"]{
		--lumo-clickable-cursor: pointer;
	     cursor: var(--lumo-clickable-cursor);
	   }	  
    </style>
  </template>
</dom-module>

<dom-module id="my-dialog-customizations" theme-for="vaadin-dialog-overlay">
  <template>
    <style>
	  :host([theme~="custom-dialog"]) [part="overlay"] {
	    border: 1px solid #007dc3;
	    width: 50%;
		height: 50%;
	  }
	  	  :host([theme~="custom-dialog"]) [part="content"] {
	    padding: 5px;
	  }
	</style>
  </template>
</dom-module>
 <custom-style> 
   <style > 
  
   html{ 
     font-size: var(--lumo-font-size-s);  
    --lumo-primary-color: #007dc3;
   } 

 @keyframes spinner {
     0% {
         transform: translate3d(-50%, -50%, 0) rotate(0deg);
    }
     100%{
        transform:translate3d(-50%,-50%,0) rotate(360deg);
    }
}
 .v-loading-indicator::before {
     background: rgba(0, 0, 0, .5);
     display: inline-block;
     z-index: 999;
     display: flex;
     animation: 1.5s linear infinite spinner;
     animation-play-state: inherit;
     border: solid 6px #cfd0d1;
     border-bottom-color: #1c87c9;
     border-radius: 50%;
     content: "";
     height: 99px;
     width: 99px;
     position: absolute;
     top: 50%;
     left: 50%;
     transform: translate3d(-50%, -50%, 0);
     will-change: transform;
}


/* Spinner loading Indicator */

.crud-split-view [part="toolbar"]{
	order: -1;
}

.my-grid {
	font-size: 11pt;
	padding-left: 0;
	padding-right: 0;
	padding-top: 0;
	padding-bottom: 0;
}

.total-span{	
	font-size: 11pt;
	font-weight: bold;
	padding-right: 2em;
}

.footer{
	
	font-size: 8pt;
	bottom: 1px;
}

.my-Cell {
	font-size: 12pt;
	background-color: #D0DFEF;
	color: black; 
	border : 1px solid black;
}

.bold{
	font-weight: bold;
}

.my-Border {
	font-size: 10pt;
	border : 1px solid black;
}

 .login-general { 
 	color: white; /* color of text */ 
 	background: #42587e; 
	font-weight: bold; 
 	border-bottom: solid 3px #a9b3ba; 
	padding-top: 10px; 
 } 
 

 .login-box { 
	
 } 

 .login-logo { 
	text-align: center; 
 	background-image: url("./images/nuiva-without-background.png"); 	 
 	background-repeat: no-repeat; 
 	background-position: center; 
 	background-color: white; 
 } 
 .login-field {	 
 	min-height: 30px; 
 	width: 250px; 
 	margin-left: 10px; 
 	border: solid 1px transparent; 
 	-moz-border-radius: 4px; 
 	-webkit-border-radius: 4px; 
 	z-index: 1; 
 } 
 
 .login-field-caption { 
 	line-height: 200% 
 } 

 /* 'Log in' Button */ 
 .login-button { 
 	text-align: center; 
 	line-height: 200%; 
 	margin-left: 10px; 
 	float: right; 
 	width: 80px; 
 	height: 30px; 
 	color: blue; 
 	font-size: 14px; 
 	background-color: #55ba49; 
 	border: solid 1px transparent; 
 	font-weight: bold; 
 	cursor: pointer; 
 	-moz-border-radius: 4px; 
	-webkit-border-radius: 4px; 
 } 

 .login-button:hover { 
 	background-color: #86e379; 
 }
 

vaadin-context-menu-item{
	--lumo-clickable-cursor: pointer;
     cursor: var(--lumo-clickable-cursor);
}

 .menubar{
	background-color: #92b6db;
	--lumo-primary-color: #92b6db;
	color:white;
	font-weight:bold;	
 }

#toggleButton{
	--lumo-clickable-cursor: pointer;
	cursor: var(--lumo-clickable-cursor);
}

[role=button]{
	--lumo-clickable-cursor: pointer;
	cursor: var(--lumo-clickable-cursor);
}
.header-style{
		font-size: 16px;
		font-weight: bold;
		color: var(--lumo-primary-text-color);
}
.srd-milestone-tabs{
	margin-top: 0;
	background: #EFEFEF;
	width: 100%;
}

.srd-task-completed {
	background-color: green;
	border: solid 3px;
	border-color: green;
	color: white;
	border-radius: 6px;
	font-size: 12px;
}

.srd-task-assigned {
	background-color: yellow;
	border: solid 3px;
	border-color: yellow;
	color: black;
	border-radius: 6px;
	font-size: 12px;
}

.srd-task-not-assigned {
	background-color: red;
	border: solid 3px;
	border-color: red;
	color: white;
	border-radius: 6px;
	font-size: 12px;
}

.srd-task-approved {
	background-color: green;
	border: solid 3px;
	border-color: green;
	color: white;
	border-radius: 6px;
	font-size: 12px;
}

.srd-task-rejected {
	background-color: red;
	border: solid 3px;
	border-color: red;
	color: white;
	border-radius: 6px;
	font-size: 12px;
}

.srd-task-grid {
	background-color: white;
	color: black;
	font-size: 12px;
}

.srd-task-grid {
	background-color: white;
	color: black;
	font-size: 12px;
}
.srd-logged-user {
	background: background: var(--lumo-base-color) linear-gradient(var(--lumo-tint-5pct), var(--lumo-tint-5pct));
  	color: white;
  	font-weight: bold;
  	font-size: var(--lumo-font-size-l);
	display: inline-flex;
    align-items: center;
}
.filter-layout {
	margin-bottom: 30px;
	background: var(--lumo-contrast-5pct);
	padding: 10px;
}
.service-layout{
display: inline-block;
flex-wrap: wrap;
}
.service-title{
	margin: 10px;
}
.service-items {
 	margin: 5px;
	padding: 5px;
	color: var(--lumo-primary-text-color);
 	font-size: var(--lumo-font-size-s);
	background-color: var(--lumo-shade-5pct);
	border-radius: var(--lumo-border-radius-s);
}
.margin-left-item {
	margin-left: auto;
}
.close-btn {
	margin-left: auto;
	margin-top: 0;
}
</style> 
</custom-style>`;

document.head.appendChild($_documentContainer.content);
