package viewmodel

class EntryViewModel (private val repositoriSiswa: RepositoriSiswa): ViewModel(){
    //    berisikan status siswa saat ini
    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set
    //    fungsi untuk memvalidasi input
    private fun validasiInput(uiState: DetailSiswa = uiStateSiswa.detailSiswa): Boolean{
        return with(uiState){
            nama.isNotBlank() && alamat.isNotBlank() && telepon.isNotBlank()
        }
    }
    fun updateUiState(detailSiswa: DetailSiswa){
        uiStateSiswa =
            UIStateSiswa(detailSiswa = detailSiswa, isEntryValid = validasiInput(detailSiswa))
    }
}