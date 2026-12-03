PIXEL-ART TOP-DOWN SHIP WAKE | GDX Particle Editor 1.0.9
====================================================

Vsebina:
  ship_wake_down.p : ladja pluje NAVZGOR; voda se premika NAVZDOL (Y-).
  ship_wake_up.p   : ladja pluje NAVZDOL; voda se premika NAVZGOR (Y+).
  wake_foam.png    : pixel art bela pena, prosojno ozadje.
  wake_drop.png    : pixel art bele kapljice, prosojno ozadje.

IMPORT:
  1. ODPACKAJ celoten ZIP.
  2. Odpri GDX Particle Editor 1.0.9 > Open > ship_wake_down.p.
  3. Ce editor vprasa za slike, pokazi na png datoteki v isti mapi.
  4. Preveri, da so v seznamu trije emitterji:
     Foam_Left, Foam_Right, Bubbles_Center.
  5. V igri nastavi pozicijo efekta na SREDINO KRMNEGA DELA ladje.

Priporoceno za ladjo priblizno 32x48 ali 48x64 px.
Emitterji imajo X/Y Offset sami: -9/9 in +/-16 oziroma 18 px.

NAVODILA ZA PIXEL ART:
  Pri ustvarjanju Texture za png uporabi filter Nearest.
  Attached: false (stari delci ostanejo za ladjo).
  Continuous: true; Additive: false.
  Pozicijo ParticleEffect posodabljaj, dokler se ladja premika,
  vendar ne premikaj vec ze nastalih delcev z ladjo.

POMEMBNO:
  Sprite.flipY() ali TextureRegion.flip(false,true) obrne zgolj
  sliko delca, NE smeri gibanja. Za drugo smer uvozi drugi .p,
  ali klici ParticleEffect.flipY() na instanci efekta (enkrat).
  Ce ima tvoja igra drugacen koordinatni sistem, smer preveri v igri.

STRUKTURA .p:
  Ustvarjena po ParticleEmitter.save() / ParticleEffect.save()
  iz libGDX: posebni vrstni red, independent za Life,
  loceni X Scale / Y Scale, tocno zahtevane prazne vrstice.
