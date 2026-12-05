// Isi default untuk kegiatan baru supaya cocok dengan KegiatanDto di aplikasi
module.exports = (req, res, next) => {
  if (req.method === 'POST' && req.body) {
    if (req.body.status === undefined) req.body.status = 'Dijadwalkan'
    if (req.body.deskripsi === undefined) req.body.deskripsi = null
  }
  next()
}
