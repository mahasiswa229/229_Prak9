package viewmodel

class EntryViewModel (private val repositoriSiswa: RepositoriSiswa): ViewModel(){
    //    berisikan status siswa saat ini
    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set
}