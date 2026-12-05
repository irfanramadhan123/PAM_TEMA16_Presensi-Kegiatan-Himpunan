// Server untuk Render: membaca port dari variabel PORT yang diberikan Render
const jsonServer = require('json-server')
const path = require('path')

const server = jsonServer.create()
const router = jsonServer.router(path.join(__dirname, 'db.json'))
const middlewares = jsonServer.defaults()

server.use(middlewares)
server.use(jsonServer.bodyParser)
server.use(require('./middleware'))
server.use(router)

const port = process.env.PORT || 3000
server.listen(port, '0.0.0.0', () => {
  console.log(`API berjalan di port ${port}`)
})
