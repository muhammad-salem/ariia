module ariia.cli.api {
	requires static lombok;
	requires jansi;
	requires lawnha;
	requires ariia.core.api;
	requires ariia.models;
	requires ariia.utils;
	requires ariia.logger;
	exports org.ariia.cli;
}
