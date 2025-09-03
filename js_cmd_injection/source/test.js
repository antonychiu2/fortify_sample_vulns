const exec = require('child_process').exec;

module.exports.ping = function (req, res) {
	exec('ping -c 2 ' + req.body.address, function (err, stdout, stderr) {
		output = stdout + stderr
		res.render('app/ping', {
			output: output
		})
	})
}
module.exports.backupNewsletterDb = function (backupFile, name) {
	exec(
		`gzip ${name} ${backupFile} `,
		function (err, data) {
			if (err) throw err;
			Logger.debug(`Email database backed up to ${backupFile}.`);
		}
	);
}
module.exports.ls = function (user_input) {
	exec('ls -l "path\\ with\\ spaces" ' + user_input + ".png", function (err, stdout, stderr) {
		output = stdout + stderr
		res.render('app/ping', {
			output: output
		})
	})
}
module.exports.ignore = function (user_input) {
	exec('ls -l || ping ' + user_input, function (err, stdout, stderr) {
		output = stdout + stderr
		res.render('app/ping', {
			output: output
		})
	})
}
