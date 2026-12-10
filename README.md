# Fire TV Live

App Android TV / Fire TV (nome sulle TV: **Fire TV Live**) per guardare i canali in diretta delle liste **World Live TV**, senza Kodi.
Usa le stesse sorgenti dell'addon Kodi *World Live TV* (`plugin.video.wltvhelper`,
repository <https://github.com/WorldLiveTV/WorldLiveTV.github.io>): le liste M3U pubblicate su
`tvchannels.worldtvlive.eu` e, per i canali che nella lista sono link `plugin://plugin.video.wltvhelper/play/…`,
la stessa logica dei moduli *broadcaster* dell'addon (Rai, Mediaset, La7, Discovery, Sky, Pluto TV, Rakuten,
Samsung TV Plus, regionali…), riscritta in Kotlin. Il player è ExoPlayer (HLS, DASH, Widevine).

## Uso col telecomando

| Tasto | Video a schermo intero | Pannello aperto |
|---|---|---|
| ▲ ▼, CH+ CH− | canale precedente / successivo (e riquadro col programma) | si muove nell'elenco |
| OK, ◀ | apre il pannello (◀: vista **Canali**) | OK guarda il canale |
| OK tenuto premuto | ★ preferito sì / no per il canale in onda | ★ preferito sì / no per il canale selezionato |
| ▶, ⏩ | apre la **Guida TV** (programmi in onda) | nell'elenco ⏪ ⏩ = **pagina su / giù** |
| ⏯ | ricarica il canale | nell'elenco: **inizio / fine** dell'elenco |
| ≡ Menu | **ricerca**: pannello aperto e tastiera nel campo Cerca | dall'elenco torna su dov'eri in alto (campo di ricerca, Canali, Guida TV o Elenchi); da lì torna nell'elenco sulla tua riga |
| ≡ Menu tenuto premuto | **riscarica gli elenchi** | idem |
| ▲ in cima all'elenco | | campo di ricerca, poi la riga in alto con **Canali / Guida TV** e **Elenchi**; ▼ torna nell'elenco |
| 0–9 | numero del canale (LCN) | idem |
| Indietro | apre il **pannello** sul **canale in onda** | tastiera aperta: la chiude e torna nell'elenco; altrimenti **torna al canale** (la ricerca resta finché non premi ✕). Per uscire dall'app: tasto **Home** |

- **Pannello**, semitrasparente così il video resta visibile dietro: a **sinistra** in alto i pulsanti **Canali** e
  **Guida TV** (quello attivo è pieno e col pallino) e, sulla stessa riga a destra, **Elenchi**, sotto il
  campo di ricerca con **✕ Azzera ricerca** e l'**elenco** (la riga selezionata è chiara con il testo scuro). A
  **destra** la **scheda** della riga selezionata: logo, numero e nome del canale, cartella, programma in onda con
  orario, minuti mancanti, barra di avanzamento e **descrizione**, e il programma successivo.
  L'elenco è **unico**: in cima *★ Preferiti*, poi tutti i canali. Gli elenchi numerati (DTT)
  sono in **ordine di numero del canale** come su un televisore (1…9, 20…, i 900 in fondo), il gruppo è scritto
  sulla riga; gli altri hanno dei piccoli **divisori di cartella** («elenco › gruppo» e numero di canali) e ogni
  canale riporta anche la sua cartella a destra del nome. I preferiti compaiono di nuovo più sotto, al loro posto.
- **Ricerca**: cerca nel nome, nel numero, nel **programma in onda** e nella **cartella** (elenco, gruppo, categoria).
  OK (o «Vai») sulla tastiera **non avvia nulla**: chiude la tastiera e porta sul primo risultato. La ricerca
  **resta attiva**: guardi un canale, riapri il pannello e trovi ancora l'elenco filtrato, sul canale dove eri, finché
  non premi **✕ Azzera ricerca**; allora torna tutto l'elenco **sul punto dove eri prima di cercare**.
  Canali e Guida TV hanno ognuno la sua ricerca e la sua posizione, tenute quando si passa dall'una all'altra.
- **Elenchi**: una sola schermata con **tutti gli elenchi**: in cima la riga *Tutti gli elenchi, di ogni categoria*
  (attiva o disattiva tutto, qualunque sezione), poi gli *Attivi*, poi le sezioni come nell'addon:
  *Liste WLTV* (DTT, Vari, Regionali, Radio, Pluto TV, Samsung TV, Rakuten, WeDoTv…), *TV dal mondo* (un elenco per
  paese, liste iptv-org), *Webcam* (SkylineWebcams per paese) e *Radio dal mondo* (per paese), ognuna con la riga
  *Tutti*, e in fondo l'**URL personalizzato** di una lista M3U. OK attiva o disattiva e **salva subito** (nessun
  pulsante di conferma). ≡ apre la **ricerca** (anche a voce: «Francia», «webcam Italia»), *Tutti* vale per quelli
  trovati. **Indietro chiude sempre** e tiene le spunte così come sono (non annulla niente): i canali si
  ricaricano con gli elenchi attivi. Ricerca e posizione restano per la volta dopo; ✕ azzera la ricerca e torna sulla
  riga dove eri. ⏪ ⏩ pagina, ⏯ inizio/fine, ≡ passa tra ricerca ed elenco. **Aggiorna tutto** riscarica gli elenchi attivi, gli indici e la guida TV **in sottofondo** (in basso a destra un piccolo indicatore con «Aggiorno gli elenchi: N di 561»; si continua a guardare e a usare il pannello). Gli elenchi attivi che non danno canali (vuoti o sito che non risponde) sono segnati «vuoto o non raggiungibile»; il numero degli elenchi è sempre quello delle spunte. Si possono attivare **più elenchi insieme**. Il predefinito è *DTT*. I canali di tutti gli elenchi attivi finiscono
  in un'unica lista, divisa in cartelle per elenco e per gruppo, ognuna con il **numero di canali**.
  Gli elenchi restano in memoria e funzionano anche senza rete: all'avvio i canali compaiono subito dalla copia salvata,
  e gli elenchi con più di 3 giorni si aggiornano in sottofondo (più alla volta), senza spostarti dalla riga dove sei.
  Tenendo premuto ≡ si riscarica tutto. Gli elenchi spenti vengono cancellati dalla TV.
- **Guida programmi**: la guida EPG di WLTV (`epg-guide.com/wltv.xz`, la stessa dell'addon) viene scaricata una volta al giorno e letta
  sulla TV. Sotto ogni canale c'è il **programma in onda** con orario e barra di avanzamento. Cambiando canale
  compare per qualche secondo un riquadro con logo, programma, ora di inizio e di fine, **barra di avanzamento**,
  minuti mancanti e programma successivo.
- **Guida TV**: vista per **programmi** invece che per canali: *In onda ora* (in ordine di titolo), *Tra poco*
  (le prossime 4 ore, in ordine di orario); per ognuno il canale, la categoria, l'orario e
  quanto manca. OK guarda il canale che lo trasmette.
- **Preferiti**: **OK tenuto premuto** su un canale dell'elenco (o col video a schermo intero, sul canale che stai
  guardando) lo mette o lo toglie dai preferiti; sui canali preferiti compare ★. Il blocco *★ Preferiti* sta in cima
  all'elenco. I preferiti sono salvati per intero, quindi **restano anche se spegni l'elenco** da cui vengono e
  partecipano alla ricerca.
- **Posizione sempre tenuta**: l'elenco ricorda la riga selezionata e lo scorrimento in ogni passaggio: video ⇄
  pannello (riapre sul canale in onda), ricerca e azzeramento (torni dov'eri prima
  di cercare), Canali ⇄ Guida TV, Elenchi e ritorno, e anche alla riapertura dell'app (con la ricerca che era attiva).
- **Ricerca vocale**: premi ≡ (o *Cerca*), poi il tasto microfono della tastiera Fire TV e di' il nome
  del canale («Rai tre», «canale cinque», «la sette», «venti») oppure di un **programma in onda** («Un posto al
  sole»): trova il canale che lo sta trasmettendo. I risultati compaiono mentre parli; «Vai» sulla
  tastiera avvia il primo. Il tasto microfono del telecomando *fuori* dalla tastiera apre sempre Alexa: Fire OS non lo
  passa alle app.
- **Loghi**: quelli della lista o, se mancano, quelli della guida EPG di WLTV (la stessa che Kodi usa per i loghi);
  i TGR prendono il logo di Rai 3; senza logo compare un riquadro colorato con le iniziali.
- I canali YouTube sono **saltati**: non compaiono negli elenchi (nell'addon aprivano il plugin YouTube) e l'app non
  apre mai l'app YouTube.

## Build

Ogni push su `main` costruisce l'APK con GitHub Actions (`.github/workflows/build.yml`) e lo pubblica come release
`build-N`. Installazione sulla TV (ADB di rete attivo):

```powershell
gh release download -R mefistofelix/wltv-firetv -p "*.apk" -D out --clobber
adb connect 192.168.1.43:5555
adb install -r (Get-ChildItem out\*.apk | Sort-Object LastWriteTime | Select-Object -Last 1).FullName
```

Oppure `tools\install.ps1 -Device 192.168.1.43:5555`.

## Note

- I resolver seguono l'addon 1.2.14 con l'hotfix 121418. Quando i siti cambiano, l'addon pubblica un nuovo hotfix:
  il confronto con `broadcaster/*.py` dice cosa aggiornare in `Resolver.kt`.
- Molti flussi sono riservati all'Italia (geoblocco).

## Aggiornamenti automatici

Come FireBro: all'avvio e ogni volta che torna in primo piano (al massimo ogni 2 minuti) WLTV legge
`wltv.json` nel repository pubblico [mefistofelix/firetv-apps](https://github.com/mefistofelix/firetv-apps).
Se c'è una versione più nuova la propone: *Installa* la scarica, ne controlla lo SHA-256 e apre la schermata di
installazione di Fire TV (serve confermare con «Installa»); *Più tardi* la ripropone dopo 12 ore. Dopo
l'aggiornamento WLTV si riapre da sola. La prima volta Fire OS chiede di attivare *Installa app sconosciute* per WLTV.

La pubblicazione si fa dal PC come in FireBro, con il login `gh` locale (nessun token salvato nel repository):
dopo `git push`, `bash scripts/release.sh` aspetta la build di GitHub Actions, scarica l'APK in `out/apk` e lo
pubblica con `scripts/publish-update.sh` (release `wltv-N` di firetv-apps e `wltv.json`).
